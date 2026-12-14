package com.staybooking.bookmovie.recommendation;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.staybooking.bookmovie.review.ReviewResponse;
import com.staybooking.bookmovie.security.LoginMember;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/recommendations")
@RequiredArgsConstructor
public class RecommendationController {

    private final RecommendationService recommendationService;

    // ---- 로그인한 모든 사용자 ----

    @GetMapping
    public List<RecommendationResponse> list(@AuthenticationPrincipal LoginMember me) {
        return recommendationService.findAll(me.getId());
    }

    // 내 찜 목록에 담기
    @PostMapping("/{id}/wish")
    @ResponseStatus(HttpStatus.CREATED)
    public ReviewResponse wish(@AuthenticationPrincipal LoginMember me, @PathVariable Long id) {
        return recommendationService.addToWishlist(id, me.getId());
    }

    // 내 별점 남기기/바꾸기: PUT /recommendations/3/rating?score=4
    @PutMapping("/{id}/rating")
    public RecommendationResponse rate(@AuthenticationPrincipal LoginMember me,
                                       @PathVariable Long id,
                                       @RequestParam int score) {
        return recommendationService.rate(id, me.getId(), score);
    }

    @GetMapping("/{id}/comments")
    public List<CommentResponse> comments(@AuthenticationPrincipal LoginMember me,
                                          @PathVariable Long id) {
        return recommendationService.findComments(id, me.getId());
    }

    @PostMapping("/{id}/comments")
    @ResponseStatus(HttpStatus.CREATED)
    public CommentResponse addComment(@AuthenticationPrincipal LoginMember me,
                                      @PathVariable Long id,
                                      @Valid @RequestBody CommentRequest request) {
        return recommendationService.addComment(id, me.getId(), request.content());
    }

    // 본인 댓글 또는 관리자만 (서비스에서 확인)
    @DeleteMapping("/{id}/comments/{commentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteComment(@AuthenticationPrincipal LoginMember me,
                              @PathVariable Long id,
                              @PathVariable Long commentId) {
        recommendationService.deleteComment(id, commentId, me.getId(), isAdmin(me));
    }

    // ---- 관리자만 (SecurityConfig에서 막음) ----

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RecommendationResponse create(@Valid @RequestBody RecommendationRequest request) {
        return recommendationService.create(request);
    }

    @PutMapping("/{id}")
    public RecommendationResponse update(@PathVariable Long id,
                                         @Valid @RequestBody RecommendationRequest request) {
        return recommendationService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        recommendationService.delete(id);
    }

    private boolean isAdmin(LoginMember me) {
        return me.getAuthorities().stream()
                .anyMatch(a -> "ROLE_ADMIN".equals(a.getAuthority()));
    }
}