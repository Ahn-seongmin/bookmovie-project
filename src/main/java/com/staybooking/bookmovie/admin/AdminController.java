package com.staybooking.bookmovie.admin;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

// /admin/** 주소는 SecurityConfig 에서 관리자만 접근하도록 막음
@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/members")
    public List<AdminMemberResponse> members() {
        return adminService.findMembers();
    }

    @GetMapping("/reviews")
    public List<AdminReviewResponse> reviews() {
        return adminService.findReviews();
    }
}
