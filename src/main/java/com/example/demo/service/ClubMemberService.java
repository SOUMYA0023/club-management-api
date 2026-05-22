package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.ClubMember;
import com.example.demo.repository.ClubMemberRepository;

@Service
public class ClubMemberService {

    private final ClubMemberRepository repo;

    public ClubMemberService(ClubMemberRepository repo) {
        this.repo = repo;
    }

    public ClubMember addMember(ClubMember member) {
        return repo.save(member);
    }

    public List<ClubMember> getAllMembers() {
        return repo.findAll();
    }
}