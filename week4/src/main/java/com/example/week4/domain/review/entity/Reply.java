package com.example.week4.domain.review.entity;

import com.example.week4.global.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor @Builder
public class Reply extends BaseEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Lob @Column(nullable=false)
    private String content;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="review_id", nullable=false, unique=true)
    private Review review;
}
