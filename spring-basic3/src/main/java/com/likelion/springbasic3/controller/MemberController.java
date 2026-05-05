package com.likelion.springbasic3.controller;

import com.likelion.springbasic3.entity.Member;
import com.likelion.springbasic3.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * [Controller 계층]
 * - 클라이언트의 HTTP 요청을 받아서 응답을 반환하는 계층
 * - 요청 처리 후 비즈니스 로직은 Service에 위임
 *
 * @RestController: @Controller + @ResponseBody
 *   → 반환값을 JSON으로 자동 변환하여 응답
 * @RequestMapping: 이 컨트롤러의 공통 URL prefix 설정
 */
@RestController
@RequestMapping("/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    /**
     * 회원 등록
     * POST /members?name=홍길동&email=hong@test.com
     */
    @PostMapping
    public Member join(@RequestParam String name,
                       @RequestParam String email) {
        return memberService.join(name, email);
    }

    /**
     * 전체 회원 조회
     * GET /members
     */
    @GetMapping
    public List<Member> findAll() {
        return memberService.findAll();
    }

    /**
     * 이름으로 회원 조회
     * GET /members/search?name=홍길동
     */
    @GetMapping("/search")
    public Member findByName(@RequestParam String name) {
        return memberService.findByName(name);
    }
}
