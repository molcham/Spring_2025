package com.example.springstudy_2025.user.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.boot.autoconfigure.domain.EntityScan;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "users")
@Getter @NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor @Builder
public class User {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, unique=true, length=50)
    private String loginId;        // 로그인 아이디

    @Column(nullable=false, length=50)
    private String realName;       // 실명

    @Enumerated(EnumType.STRING)
    @Column(nullable=false, length=20)
    private SocialProvider socialProvider;  // 소셜 종류

    @Column(nullable=false)
    private LocalDateTime createdAt;

    @PrePersist
    void onCreate() { this.createdAt = LocalDateTime.now(); }
}
