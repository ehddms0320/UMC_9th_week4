package com.example.week4.domain.mission.entity;

import com.example.week4.domain.store.entity.Store;
import com.example.week4.global.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Getter @NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor @Builder
public class Mission extends BaseEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate deadline;

    // ERD 컬럼명이 conditional인 경우:
    @Column(name="conditional", length=255)
    private String conditionText;

    private Integer point;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="store_id", nullable=false)
    private Store store;
}
