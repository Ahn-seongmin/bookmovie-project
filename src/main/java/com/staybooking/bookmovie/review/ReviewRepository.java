package com.staybooking.bookmovie.review;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByMemberIdOrderByConsumedDateDesc(Long memberId);

    // 예정일이 오늘이거나 지났는데 아직 완료하지 않은 내 기록
    List<Review> findByMemberIdAndPlannedDateLessThanEqualAndStatusNotOrderByPlannedDateAsc(
            Long memberId, LocalDate date, ReviewStatus status);

    // 스케줄러용: 모든 회원 중 예정일이 정확히 오늘인 미완료 기록
    @Query("select r from Review r join fetch r.member "
            + "where r.plannedDate = :date and r.status <> :status")
    List<Review> findAllDueOn(@Param("date") LocalDate date,
                              @Param("status") ReviewStatus status);

    // 추천 작품 중복 담기 방지
    boolean existsByMemberIdAndTypeAndTitle(Long memberId, WorkType type, String title);

    // 관리자용: 모든 회원의 기록 (회원 정보 포함, 최신순)
    @Query("select r from Review r join fetch r.member order by r.createdAt desc")
    List<Review> findAllWithMember();
}