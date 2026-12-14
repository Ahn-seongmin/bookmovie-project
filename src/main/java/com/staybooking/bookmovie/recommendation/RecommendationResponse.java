package com.staybooking.bookmovie.recommendation;

import java.time.LocalDateTime;

import com.staybooking.bookmovie.review.WorkType;

public record RecommendationResponse(
        Long id,
        WorkType type,
        String title,
        String creator,
        String description,
        LocalDateTime createdAt,
        double avgRating,
        int ratingCount,
        int myRating,
        long commentCount,
        String posterUrl
) {
    public static RecommendationResponse from(Recommendation r, double avgRating, int ratingCount,
                                              int myRating, long commentCount) {
        return new RecommendationResponse(
                r.getId(), r.getType(), r.getTitle(), r.getCreator(),
                r.getDescription(), r.getCreatedAt(),
                avgRating, ratingCount, myRating, commentCount, r.getPosterUrl());
    }
}