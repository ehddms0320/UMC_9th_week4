package com.example.week4.domain.mapping.entity;

import com.example.week4.domain.member.entity.Member;
import com.example.week4.domain.term.entity.Term;
import com.example.week4.global.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="user_term")
@Getter @NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor @Builder
public class MemberTerm extends BaseEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="user_id", nullable=false)
    private Member member;

    // ERD에서 term_id2 라면 아래처럼 컬럼명만 맞춰줌
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="term_id2", nullable=false)
    private Term term;

    @Builder.Default
    @Column(name="is_agreed", nullable=false)
    private Boolean isAgreed = false;
}
