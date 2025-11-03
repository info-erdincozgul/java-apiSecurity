package com.example.security.service;

import com.example.security.entity.Member;

import java.util.List;

public interface MemberService {
    public List<Member> findAllMembers();

    public Member findMemberById(Long id);
}
