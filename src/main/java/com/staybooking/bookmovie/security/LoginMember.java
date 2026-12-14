package com.staybooking.bookmovie.security;

import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;

import com.staybooking.bookmovie.member.Member;

public class LoginMember extends User {

    private final Long id;

    public LoginMember(Member member) {
        super(member.getEmail(), member.getPassword(),
                List.of(new SimpleGrantedAuthority("ROLE_" + member.getRole().name())));
        this.id = member.getId();
    }

    public Long getId() {
        return id;
    }
}