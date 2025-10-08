package com.example.week4.domain.review.entity;

import com.example.week4.domain.member.entity.Member;
import com.example.week4.domain.store.entity.Store;
import com.example.week4.global.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor @Builder
public class Review extends BaseEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Lob @Column(nullable=false)
    private String content;

    private Float star;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="user_id", nullable=false)
    private Member member;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="store_id", nullable=false)
    private Store store;

    @OneToOne(mappedBy = "review", fetch = FetchType.LAZY)
    private Reply reply;
}
