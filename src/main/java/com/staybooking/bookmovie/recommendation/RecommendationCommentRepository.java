package com.staybooking.bookmovie.recommendation;

import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface RecommendationCommentRepository extends JpaRepository<RecommendationComment, Long> {

    // 작성자 정보까지 함께, 오래된 순
    @Query("select c from RecommendationComment c join fetch c.member "
            + "where c.recommendation.id = :id order by c.createdAt asc")
    List<RecommendationComment> findAllByRecommendationId(@Param("id") Long id);

    // 작품별 댓글 수: [작품 id, 개수]
    @Query("select c.recommendation.id, count(c) from RecommendationComment c "
            + "where c.recommendation.id in :ids group by c.recommendation.id")
    List<Object[]> countByRecommendationIds(@Param("ids") Collection<Long> ids);

    void deleteByRecommendationId(Long recommendationId);
}
