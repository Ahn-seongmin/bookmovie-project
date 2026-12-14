package com.staybooking.bookmovie.review;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record ReviewResponse(
        Long id,
        Long memberId,
        WorkType type,
        String title,
        String creator,
        int rating,
        String memo,
        LocalDate consumedDate,
        ReviewStatus status,
        LocalDate plannedDate,
        LocalDateTime createdAt,
        String posterUrl
) {
    public static ReviewResponse from(Review r) {
        return new ReviewResponse(
                r.getId(), r.getMember().getId(), r.getType(), r.getTitle(),
                r.getCreator(), r.getRating(), r.getMemo(),
                r.getConsumedDate(), r.getStatus(), r.getPlannedDate(),
                r.getCreatedAt(), r.getPosterUrl());
    }
}