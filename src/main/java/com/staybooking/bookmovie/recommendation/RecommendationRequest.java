package com.staybooking.bookmovie.recommendation;

import com.staybooking.bookmovie.review.WorkType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RecommendationRequest(
        @NotNull WorkType type,
        @NotBlank @Size(max = 200) String title,
        @Size(max = 100) String creator,
        @Size(max = 1000) String description,
        @Size(max = 200000)
        @Pattern(regexp = "(?is)^(https?://|data:image/(png|jpe?g|webp|gif);base64,).*")
        String posterUrl
) {
}