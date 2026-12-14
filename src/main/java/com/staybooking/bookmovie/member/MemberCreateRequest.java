package com.staybooking.bookmovie.member;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MemberCreateRequest(
        @NotBlank @Email String email,
        @NotBlank String password,
        @NotBlank @Size(max = 30) String nickname
) {
}