package com.likelion.springbasic3.service;

import com.likelion.springbasic3.entity.Member;
import com.likelion.springbasic3.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * [Service 계층]
 * - 비즈니스 로직을 처리하는 계층
 * - Controller와 Repository 사이에서 중간 역할을 담당
 *
 * @Service: 해당 클래스를 스프링 빈으로 등록 (Service 계층임을 명시)
 * @RequiredArgsConstructor: final 필드를 파라미터로 받는 생성자 자동 생성
 *   → 생성자 주입 방식으로 MemberRepository를 주입받음
 */
@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;

    /**
     * 회원 등록
     * @Transactional: 메서드 실행을 하나의 트랜잭션으로 묶음
     *   → 중간에 오류 발생 시 자동 롤백
     */
    @Transactional
    public Member join(String name, String email) {
        Member member = new Member(name, email);
        return memberRepository.save(member);
    }

    /**
     * 전체 회원 조회
     * @Transactional(readOnly = true): 읽기 전용 트랜잭션
     *   → 변경 감지(dirty checking)를 비활성화하여 성능 최적화
     */
    @Transactional(readOnly = true)
    public List<Member> findAll() {
        return memberRepository.findAll();
    }

    /**
     * 이름으로 회원 조회
     */
    @Transactional(readOnly = true)
    public Member findByName(String name) {
        return memberRepository.findByName(name);
    }
}
