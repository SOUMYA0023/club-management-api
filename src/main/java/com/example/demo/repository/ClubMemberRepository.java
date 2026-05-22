package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.ClubMember;

public interface ClubMemberRepository extends JpaRepository<ClubMember, Integer> {

}