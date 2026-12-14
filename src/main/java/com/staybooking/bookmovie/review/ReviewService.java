package com.staybooking.bookmovie.review;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.staybooking.bookmovie.member.Member;
import com.staybooking.bookmovie.member.MemberRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final MemberRepository memberRepository;

    public ReviewResponse create(Long memberId, ReviewRequest req) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "회원이 없습니다."));
        Review review = new Review(member, req.type(), req.title(), req.creator(),
                ratingOf(req), req.memo(), consumedDateOf(req),
                req.status(), req.plannedDate());
        review.changePoster(req.posterUrl());
        return ReviewResponse.from(reviewRepository.save(review));
    }

    @Transactional(readOnly = true)
    public List<ReviewResponse> findByMember(Long memberId) {
        return reviewRepository.findByMemberIdOrderByConsumedDateDesc(memberId)
                .stream().map(ReviewResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public List<ReviewResponse> findReminders(Long memberId) {
        return reviewRepository
                .findByMemberIdAndPlannedDateLessThanEqualAndStatusNotOrderByPlannedDateAsc(
                        memberId, LocalDate.now(), ReviewStatus.DONE)
                .stream().map(ReviewResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public ReviewResponse find(Long id, Long memberId) {
        return ReviewResponse.from(getOwned(id, memberId));
    }

    public ReviewResponse update(Long id, Long memberId, ReviewRequest req) {
        Review review = getOwned(id, memberId);
        review.update(req.type(), req.title(), req.creator(),
                ratingOf(req), req.memo(), consumedDateOf(req),
                req.status(), req.plannedDate());
        review.changePoster(req.posterUrl());
        return ReviewResponse.from(review);
    }

    public void delete(Long id, Long memberId) {
        reviewRepository.delete(getOwned(id, memberId));
    }

    // 완료한 기록만 별점(1~5)을 받고, 나머지는 0으로 저장
    private int ratingOf(ReviewRequest req) {
        if (req.status() == ReviewStatus.DONE) {
            if (req.rating() < 1) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "완료한 기록에는 별점(1~5)이 필요합니다.");
            }
            return req.rating();
        }
        return 0;
    }

    // 완료인데 날짜가 비어 있으면 오늘로 채움
    private LocalDate consumedDateOf(ReviewRequest req) {
        if (req.status() == ReviewStatus.DONE && req.consumedDate() == null) {
            return LocalDate.now();
        }
        return req.consumedDate();
    }

    private Review getOwned(Long id, Long memberId) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "기록이 없습니다."));
        if (!review.getMember().getId().equals(memberId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "본인의 기록만 접근할 수 있습니다.");
        }
        return review;
    }
}