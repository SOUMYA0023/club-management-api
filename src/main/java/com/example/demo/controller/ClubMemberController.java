package com.example.demo.controller;import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.ClubMember;
import com.example.demo.service.ClubMemberService;

@RestController
@RequestMapping("/members")
public class ClubMemberController {

    private final ClubMemberService service;

    public ClubMemberController(ClubMemberService service) {
        this.service = service;
    }

    @PostMapping
    public ClubMember addMember(@RequestBody ClubMember member) {
        return service.addMember(member);
    }

    @GetMapping
    public List<ClubMember> getAllMembers() {
        return service.getAllMembers();
    }
}