package com.staybooking.bookmovie.review;

import java.time.LocalDate;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ReviewRequest(
        @NotNull WorkType type,
        @NotBlank @Size(max = 200) String title,
        @Size(max = 100) String creator,
        @Min(0) @Max(5) int rating,
        @Size(max = 2000) String memo,
        LocalDate consumedDate,
        @NotNull ReviewStatus status,
        LocalDate plannedDate,
        @Size(max = 200000)
        @Pattern(regexp = "(?is)^(https?://|data:image/(png|jpe?g|webp|gif);base64,).*")
        String posterUrl
) {
}