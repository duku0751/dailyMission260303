package com.example.mission02.controller;

import com.example.mission02.model.Member;
import com.example.mission02.model.Product;
import com.example.mission02.repository.MemberRepository;
import com.example.mission02.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.apache.catalina.User;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@Service
@AllArgsConstructor
@RequestMapping("/product")
public class ProductController {
    private ProductRepository productRepository;
    private MemberRepository memberRepository;

    @PreAuthorize("permitAll()")
    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("products", productRepository.findAll());
        return "product/list";
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER')")
    @GetMapping("/add")
    public String addPage() {
        //productRepository.save(product);
        return "/product/add";
    }


    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER')")
    @PostMapping()
    public String create(Product product, @AuthenticationPrincipal UserDetails userDetails) {
        Member member = memberRepository.findByEmail(userDetails.getUsername()).orElseThrow();
        product.setMember(member);
        productRepository.save(product);
        return "redirect:/product/list";
    }
}
