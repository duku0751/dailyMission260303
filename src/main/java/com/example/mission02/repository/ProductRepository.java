package com.example.mission02.repository;

import com.example.mission02.model.Product;
import com.example.mission02.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    public List<Product> findByMember(Member member);
}
