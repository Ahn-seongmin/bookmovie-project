package com.staybooking.bookmovie.member;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class AdminInitializer implements ApplicationRunner {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.email:}")
    private String adminEmail;

    @Value("${app.admin.password:}")
    private String adminPassword;

    @Value("${app.admin.nickname:관리자}")
    private String adminNickname;

    @Override
    public void run(ApplicationArguments args) {
        if (adminEmail.isBlank()) {
            return;
        }

        memberRepository.findByEmail(adminEmail).ifPresentOrElse(
                member -> {
                    // 이미 있는 계정이면 관리자로 승격 (비밀번호는 그대로)
                    if (member.getRole() != Role.ADMIN) {
                        member.promoteToAdmin();
                        memberRepository.save(member);
                        log.info("[관리자] {} 계정을 관리자로 승격했습니다.", adminEmail);
                    }
                },
                () -> {
                    if (adminPassword.isBlank()) {
                        log.warn("[관리자] app.admin.password 가 비어 있어 관리자를 만들지 않았습니다.");
                        return;
                    }
                    memberRepository.save(new Member(
                            adminEmail, passwordEncoder.encode(adminPassword), adminNickname, Role.ADMIN));
                    log.info("[관리자] 관리자 계정 {} 을(를) 만들었습니다.", adminEmail);
                });
    }
}
