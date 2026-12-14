package com.staybooking.bookmovie.admin;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.staybooking.bookmovie.member.Member;
import com.staybooking.bookmovie.member.MemberRepository;
import com.staybooking.bookmovie.review.ReviewRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AdminService {

    private final MemberRepository memberRepository;
    private final ReviewRepository reviewRepository;

    public List<AdminMemberResponse> findMembers() {
        // 회원별 기록 수 계산
        Map<Long, Long> counts = reviewRepository.findAllWithMember().stream()
                .collect(Collectors.groupingBy(r -> r.getMember().getId(), Collectors.counting()));

        return memberRepository.findAll().stream()
                .sorted(Comparator.comparing(Member::getId))
                .map(m -> AdminMemberResponse.from(m, counts.getOrDefault(m.getId(), 0L)))
                .toList();
    }

    public List<AdminReviewResponse> findReviews() {
        return reviewRepository.findAllWithMember().stream()
                .map(AdminReviewResponse::from)
                .toList();
    }
}