package com.staybooking.bookmovie.recommendation;

import com.staybooking.bookmovie.common.BaseTimeEntity;
import com.staybooking.bookmovie.review.WorkType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Recommendation extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private WorkType type;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(length = 100)
    private String creator;

    @Column(length = 1000)
    private String description;   // 추천 이유
    @Column(length = 200000)
    private String posterUrl;

    public void changePoster(String posterUrl) {
        this.posterUrl = posterUrl;
    }

    public Recommendation(WorkType type, String title, String creator, String description) {
        this.type = type;
        this.title = title;
        this.creator = creator;
        this.description = description;
    }

    public void update(WorkType type, String title, String creator, String description) {
        this.type = type;
        this.title = title;
        this.creator = creator;
        this.description = description;
    }
}
