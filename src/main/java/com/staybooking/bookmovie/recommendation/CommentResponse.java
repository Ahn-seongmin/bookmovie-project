package com.staybooking.bookmovie.recommendation;

import java.time.LocalDateTime;

public record CommentResponse(
        Long id,
        Long memberId,
        String nickname,
        String content,
        LocalDateTime createdAt,
        boolean mine
) {
    public static CommentResponse from(RecommendationComment c, Long viewerId) {
        return new CommentResponse(
                c.getId(), c.getMember().getId(), c.getMember().getNickname(),
                c.getContent(), c.getCreatedAt(),
                c.getMember().getId().equals(viewerId));
    }
}
