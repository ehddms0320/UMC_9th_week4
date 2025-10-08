package com.example.week4.domain.member.entity;

import com.example.week4.domain.member.enums.Gender;
import com.example.week4.global.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "member") // user 예약어 회피
@Getter @NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor @Builder
public class Member extends BaseEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, length=20)
    private String name;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private Gender gender = Gender.NONE;

    private Integer age;

    private LocalDate birth;

    @Column(length=100)
    private String address;

    @Column(name="detail_address")
    private String detailAddress;

    @Builder.Default
    private Integer point = 0;

    @Column(nullable=false, unique=true, length=100)
    private String email;

    @Column(name="phone_number", length=40)
    private String phoneNumber;

    @Column(name="user_photo", length=255)
    private String userPhoto;
}
