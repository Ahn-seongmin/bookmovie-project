package com.staybooking.bookmovie.recommendation;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RecommendationRatingRepository extends JpaRepository<RecommendationRating, Long> {

    Optional<RecommendationRating> findByRecommendationIdAndMemberId(Long recommendationId, Long memberId);

    List<RecommendationRating> findByRecommendationIdIn(Collection<Long> recommendationIds);

    void deleteByRecommendationId(Long recommendationId);
}
