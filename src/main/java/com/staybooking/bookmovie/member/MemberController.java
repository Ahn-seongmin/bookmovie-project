package com.staybooking.bookmovie.member;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.staybooking.bookmovie.security.LoginMember;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping
    public Map<String, Object> create(@Valid @RequestBody MemberCreateRequest request) {
        if (memberRepository.existsByEmail(request.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "이미 사용 중인 이메일입니다.");
        }
        Member saved = memberRepository.save(new Member(
                request.email(),
                passwordEncoder.encode(request.password()),
                request.nickname()));
        return Map.of("id", saved.getId());
    }

    @GetMapping("/me")
    public Map<String, Object> me(@AuthenticationPrincipal LoginMember loginMember) {
        Member member = memberRepository.findById(loginMember.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "회원이 없습니다."));
        return Map.of(
                "id", member.getId(),
                "nickname", member.getNickname(),
                "role", member.getRole().name());
    }
}