package com.example.shop.member.service;

import com.example.shop.member.Member;
import com.example.shop.member.dto.MemberCreateRequest;
import com.example.shop.member.dto.MemberUpdateRequest;

import java.util.List;

public interface MemberService {
    public Long createMember(MemberCreateRequest request);
    public List<Member> getAllMembers();
    public Member getMemberById(Long id);
    public void updateMember(Long id, MemberUpdateRequest request);
    public void deleteMember(Long id);

}
