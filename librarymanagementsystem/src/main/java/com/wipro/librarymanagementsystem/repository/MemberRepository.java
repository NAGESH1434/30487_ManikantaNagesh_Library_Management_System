package com.wipro.librarymanagementsystem.repository;


import com.wipro.librarymanagementsystem.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Long> {
}
