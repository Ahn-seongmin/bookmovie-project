package com.staybooking.bookmovie.review;

import java.time.LocalDate;

import org.hibernate.annotations.ColumnDefault;

import com.staybooking.bookmovie.common.BaseTimeEntity;
import com.staybooking.bookmovie.member.Member;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Review extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "member_id")
    private Member member;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private WorkType type;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(length = 100)
    private String creator;          // 저자 또는 감독 (선택)

    @Column(nullable = false)
    private int rating;              // 별점 1~5 (0 = 아직 별점 없음)

    @Column(length = 2000)
    private String memo;

    private LocalDate consumedDate;  // 읽은/본 날짜 (완료 시)

    // 기존 기록은 DB가 자동으로 DONE을 채워준다
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @ColumnDefault("'DONE'")
    private ReviewStatus status;

    private LocalDate plannedDate;   // 예정일 (찜/진행 중)

    // 포스터/표지: 이미지 주소(URL) 또는 작게 줄인 data URL
    @Column(length = 200000)
    private String posterUrl;

    public void changePoster(String posterUrl) {
        this.posterUrl = posterUrl;
    }

    public Review(Member member, WorkType type, String title, String creator,
                  int rating, String memo, LocalDate consumedDate,
                  ReviewStatus status, LocalDate plannedDate) {
        this.member = member;
        this.type = type;
        this.title = title;
        this.creator = creator;
        this.rating = rating;
        this.memo = memo;
        this.consumedDate = consumedDate;
        this.status = status;
        this.plannedDate = plannedDate;
    }

    public void update(WorkType type, String title, String creator,
                       int rating, String memo, LocalDate consumedDate,
                       ReviewStatus status, LocalDate plannedDate) {
        this.type = type;
        this.title = title;
        this.creator = creator;
        this.rating = rating;
        this.memo = memo;
        this.consumedDate = consumedDate;
        this.status = status;
        this.plannedDate = plannedDate;
    }
}