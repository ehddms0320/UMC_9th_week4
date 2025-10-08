package com.example.week4.domain.term.entity;

import com.example.week4.domain.term.enums.TermType;
import com.example.week4.global.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor @Builder
public class Term extends BaseEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false, length=30)
    private TermType name;

    @Builder.Default
    @Column(nullable=false)
    private boolean isRequired = true;
}
