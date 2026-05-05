package com.likelion.springbasic3.repository;

import com.likelion.springbasic3.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * [Repository 계층]
 * - DB와 직접 소통하는 계층
 * - JpaRepository<엔티티 타입, PK 타입>를 상속받으면
 *   기본적인 DB 조작 메서드를 자동으로 제공받음
 *
 * 자동 제공되는 주요 메서드:
 *   - save(entity)      : 저장 / 수정
 *   - findById(id)      : ID로 단건 조회
 *   - findAll()         : 전체 조회
 *   - deleteById(id)    : ID로 삭제
 *   - count()           : 전체 개수 조회
 *
 * 구현 클래스를 직접 작성할 필요 없이
 * 인터페이스 선언만으로 Spring이 자동으로 구현체를 생성해준다.
 */
public interface MemberRepository extends JpaRepository<Member, Long> {

    // 이름으로 회원 조회 (메서드 이름 규칙만 지키면 자동 구현)
    // SELECT * FROM member WHERE name = ?
    Member findByName(String name);
}
