package com.staybooking.bookmovie.review;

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
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.staybooking.bookmovie.security.LoginMember;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReviewResponse create(@AuthenticationPrincipal LoginMember me,
                                 @Valid @RequestBody ReviewRequest request) {
        return reviewService.create(me.getId(), request);
    }

    @GetMapping
    public List<ReviewResponse> list(@AuthenticationPrincipal LoginMember me) {
        return reviewService.findByMember(me.getId());
    }

    // 예정일이 된(지난) 미완료 기록 - 화면 알림용
    @GetMapping("/reminders")
    public List<ReviewResponse> reminders(@AuthenticationPrincipal LoginMember me) {
        return reviewService.findReminders(me.getId());
    }

    @GetMapping("/{id}")
    public ReviewResponse get(@AuthenticationPrincipal LoginMember me,
                              @PathVariable Long id) {
        return reviewService.find(id, me.getId());
    }

    @PutMapping("/{id}")
    public ReviewResponse update(@AuthenticationPrincipal LoginMember me,
                                 @PathVariable Long id,
                                 @Valid @RequestBody ReviewRequest request) {
        return reviewService.update(id, me.getId(), request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@AuthenticationPrincipal LoginMember me,
                       @PathVariable Long id) {
        reviewService.delete(id, me.getId());
    }
}