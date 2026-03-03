package com.example.mission02.controller;

import com.example.mission02.model.Member;
import com.example.mission02.model.MemberUserDetails;
import com.example.mission02.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/member")
public class MemberController {
    private final MemberRepository memberRepository;

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    @GetMapping("/list")
    public String getMemberList(Model model) {
        model.addAttribute("members", memberRepository.findAll());
        return "member/list";
    }

    @PreAuthorize("isAuthenticated() and #id == #userDetails.memberId and hasAnyAuthority('ROLE_USER')")
    @GetMapping("/{id}")
    public String getMemberDetails(@PathVariable Long id,
                                   @AuthenticationPrincipal MemberUserDetails userDetails,
                                   Model model) {
        model.addAttribute("member", memberRepository.findById(id).orElseThrow());
        return "member/detail";
    }
}
