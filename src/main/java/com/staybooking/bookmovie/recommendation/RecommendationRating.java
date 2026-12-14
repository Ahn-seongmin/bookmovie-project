package com.staybooking.bookmovie.recommendation;

import com.staybooking.bookmovie.common.BaseTimeEntity;
import com.staybooking.bookmovie.member.Member;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

// 추천 작품에 대한 회원의 별점 (회원당 작품 하나에 하나만)
@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "recommendation_rating",
        uniqueConstraints = @UniqueConstraint(columnNames = {"recommendation_id", "member_id"}))
public class RecommendationRating extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "recommendation_id")
    private Recommendation recommendation;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "member_id")
    private Member member;

    @Column(nullable = false)
    private int score;   // 1~5

    public RecommendationRating(Recommendation recommendation, Member member, int score) {
        this.recommendation = recommendation;
        this.member = member;
        this.score = score;
    }

    public void changeScore(int score) {
        this.score = score;
    }
}
