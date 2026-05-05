package com.likelion.springbasic3.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * [Entity 계층]
 * - DB 테이블과 1:1로 매핑되는 클래스
 * - @Entity: JPA가 이 클래스를 테이블로 관리하도록 선언
 * - @Table: 실제 DB 테이블 이름 지정 (생략하면 클래스명 사용)
 */
@Entity
@Table(name = "member")
@Getter
@NoArgsConstructor
public class Member {

    /**
     * @Id: 기본 키(PK) 필드 지정
     * @GeneratedValue: PK 자동 증가 전략 설정
     *   - IDENTITY: DB의 AUTO_INCREMENT 방식 (H2, MySQL 등에서 사용)
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * @Column: 컬럼 상세 설정
     *   - nullable = false: NOT NULL 제약조건
     *   - length: VARCHAR 길이 설정
     */
    @Column(nullable = false, length = 20)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    // 객체 생성용 생성자 (id는 DB가 자동 부여하므로 제외)
    public Member(String name, String email) {
        this.name = name;
        this.email = email;
    }
}
