package com.example.mission02.repository;

import com.example.mission02.model.Authority;
import com.example.mission02.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuthorityRepository extends JpaRepository<Authority, Long> {
    List<Authority> findByMember(Member member);
}
