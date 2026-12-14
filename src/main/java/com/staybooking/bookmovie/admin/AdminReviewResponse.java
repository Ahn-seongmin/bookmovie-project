package com.staybooking.bookmovie.admin;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.staybooking.bookmovie.review.Review;
import com.staybooking.bookmovie.review.ReviewStatus;
import com.staybooking.bookmovie.review.WorkType;

public record AdminReviewResponse(
        Long id,
        Long memberId,
        String memberNickname,
        String memberEmail,
        WorkType type,
        String title,
        String creator,
        int rating,
        String memo,
        LocalDate consumedDate,
        ReviewStatus status,
        LocalDate plannedDate,
        LocalDateTime createdAt
) {
    public static AdminReviewResponse from(Review r) {
        return new AdminReviewResponse(
                r.getId(), r.getMember().getId(), r.getMember().getNickname(),
                r.getMember().getEmail(), r.getType(), r.getTitle(), r.getCreator(),
                r.getRating(), r.getMemo(), r.getConsumedDate(), r.getStatus(),
                r.getPlannedDate(), r.getCreatedAt());
    }
}