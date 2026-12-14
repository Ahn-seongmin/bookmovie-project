package com.staybooking.bookmovie.recommendation;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.staybooking.bookmovie.member.Member;
import com.staybooking.bookmovie.member.MemberRepository;
import com.staybooking.bookmovie.review.Review;
import com.staybooking.bookmovie.review.ReviewRepository;
import com.staybooking.bookmovie.review.ReviewResponse;
import com.staybooking.bookmovie.review.ReviewStatus;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class RecommendationService {

    private final RecommendationRepository recommendationRepository;
    private final RecommendationRatingRepository ratingRepository;
    private final RecommendationCommentRepository commentRepository;
    private final ReviewRepository reviewRepository;
    private final MemberRepository memberRepository;

    // ---------- 추천 작품 ----------

    @Transactional(readOnly = true)
    public List<RecommendationResponse> findAll(Long memberId) {
        return toResponses(recommendationRepository.findAllByOrderByCreatedAtDesc(), memberId);
    }

    public RecommendationResponse create(RecommendationRequest req) {
        Recommendation rec = new Recommendation(
                req.type(), req.title().trim(), req.creator(), req.description());
        rec.changePoster(req.posterUrl());
        recommendationRepository.save(rec);
        return toResponses(List.of(rec), null).get(0);
    }

    public RecommendationResponse update(Long id, RecommendationRequest req) {
        Recommendation rec = getOrThrow(id);
        rec.update(req.type(), req.title().trim(), req.creator(), req.description());
        rec.changePoster(req.posterUrl());
        return toResponses(List.of(rec), null).get(0);
    }

    public void delete(Long id) {
        Recommendation rec = getOrThrow(id);
        // 딸린 별점과 댓글을 먼저 지워야 작품을 지울 수 있다
        ratingRepository.deleteByRecommendationId(id);
        commentRepository.deleteByRecommendationId(id);
        recommendationRepository.delete(rec);
    }

    // 추천 작품을 내 '찜' 기록으로 담기
    public ReviewResponse addToWishlist(Long id, Long memberId) {
        Recommendation rec = getOrThrow(id);
        if (reviewRepository.existsByMemberIdAndTypeAndTitle(memberId, rec.getType(), rec.getTitle())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "이미 내 기록에 있는 작품입니다.");
        }
        Member member = getMember(memberId);
        Review review = new Review(member, rec.getType(), rec.getTitle(), rec.getCreator(),
                0, null, null, ReviewStatus.WISHLIST, null);
        review.changePoster(rec.getPosterUrl());
        return ReviewResponse.from(reviewRepository.save(review));
    }

    // ---------- 별점 ----------

    // 내 별점을 남기거나 바꾼다 (회원당 작품 하나에 하나)
    public RecommendationResponse rate(Long id, Long memberId, int score) {
        if (score < 1 || score > 5) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "별점은 1~5 사이여야 합니다.");
        }
        Recommendation rec = getOrThrow(id);
        Member member = getMember(memberId);

        RecommendationRating rating = ratingRepository
                .findByRecommendationIdAndMemberId(id, memberId).orElse(null);
        if (rating == null) {
            ratingRepository.save(new RecommendationRating(rec, member, score));
        } else {
            rating.changeScore(score);
        }
        return toResponses(List.of(rec), memberId).get(0);
    }

    // ---------- 댓글 ----------

    @Transactional(readOnly = true)
    public List<CommentResponse> findComments(Long id, Long memberId) {
        getOrThrow(id);
        return commentRepository.findAllByRecommendationId(id).stream()
                .map(c -> CommentResponse.from(c, memberId))
                .toList();
    }

    public CommentResponse addComment(Long id, Long memberId, String content) {
        Recommendation rec = getOrThrow(id);
        Member member = getMember(memberId);
        RecommendationComment saved = commentRepository.save(
                new RecommendationComment(rec, member, content.trim()));
        return CommentResponse.from(saved, memberId);
    }

    // 작성자 본인 또는 관리자만 삭제할 수 있다
    public void deleteComment(Long id, Long commentId, Long memberId, boolean admin) {
        RecommendationComment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "댓글이 없습니다."));
        if (!comment.getRecommendation().getId().equals(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "댓글이 없습니다.");
        }
        if (!admin && !comment.getMember().getId().equals(memberId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "본인의 댓글만 삭제할 수 있습니다.");
        }
        commentRepository.delete(comment);
    }

    // ---------- 내부 도우미 ----------

    // 추천 작품 목록에 평균 별점, 내 별점, 댓글 수를 붙여서 응답으로 만든다
    private List<RecommendationResponse> toResponses(List<Recommendation> recs, Long memberId) {
        if (recs.isEmpty()) {
            return List.of();
        }
        List<Long> ids = recs.stream().map(Recommendation::getId).toList();

        Map<Long, List<RecommendationRating>> ratings = ratingRepository.findByRecommendationIdIn(ids)
                .stream()
                .collect(Collectors.groupingBy(r -> r.getRecommendation().getId()));

        Map<Long, Long> commentCounts = new HashMap<>();
        for (Object[] row : commentRepository.countByRecommendationIds(ids)) {
            commentCounts.put((Long) row[0], (Long) row[1]);
        }

        return recs.stream().map(rec -> {
            List<RecommendationRating> list = ratings.getOrDefault(rec.getId(), List.of());
            double avg = list.stream().mapToInt(RecommendationRating::getScore).average().orElse(0);
            avg = Math.round(avg * 10) / 10.0;
            int mine = list.stream()
                    .filter(r -> r.getMember().getId().equals(memberId))
                    .mapToInt(RecommendationRating::getScore)
                    .findFirst().orElse(0);
            return RecommendationResponse.from(rec, avg, list.size(), mine,
                    commentCounts.getOrDefault(rec.getId(), 0L));
        }).toList();
    }

    private Member getMember(Long memberId) {
        return memberRepository.findById(memberId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "회원이 없습니다."));
    }

    private Recommendation getOrThrow(Long id) {
        return recommendationRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "추천 작품이 없습니다."));
    }
}