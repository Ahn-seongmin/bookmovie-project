package com.staybooking.bookmovie.admin;

import java.time.LocalDateTime;

import com.staybooking.bookmovie.member.Member;

public record AdminMemberResponse(
        Long id,
        String email,
        String nickname,
        String role,
        LocalDateTime createdAt,
        long reviewCount
) {
    public static AdminMemberResponse from(Member m, long reviewCount) {
        return new AdminMemberResponse(
                m.getId(), m.getEmail(), m.getNickname(), m.getRole().name(),
                m.getCreatedAt(), reviewCount);
    }
}
