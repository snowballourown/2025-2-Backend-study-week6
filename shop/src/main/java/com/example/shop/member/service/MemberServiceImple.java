package com.example.shop.member.service;


import com.example.shop.member.common.exception.BadRequestException;
import com.example.shop.member.common.exception.NotFoundException;
import com.example.shop.member.common.message.ErrorMessage;
import com.example.shop.member.repository.MemberRepository;
import com.example.shop.member.Member;
import com.example.shop.member.dto.MemberCreateRequest;
import com.example.shop.member.dto.MemberUpdateRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberServiceImple implements MemberService {

    private final MemberRepository memberRepository;

    @Transactional
    @Override
    public Long createMember(MemberCreateRequest request) {
        Member existingMember = memberRepository.findByLoginId(request.getLoginId());
        if (existingMember != null) {
            throw new BadRequestException(ErrorMessage.MEMBER_ALREADY_EXIST);
        }
        Member member = new Member(
                request.getLoginId(),
                request.getPassword(),
                request.getPhoneNumber(),
                request.getAddress()
        );
        memberRepository.save(member);
        return member.getId();
}

    @Transactional(readOnly = true)
    @Override
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public Member getMemberById(Long id) {
        Member member = memberRepository.findById(id);

        if (member == null) {
            throw new NotFoundException(ErrorMessage.MEMBER_NOT_FOUND);
        }

        return member;
    }

    @Transactional
    @Override
    public void updateMember(Long id, MemberUpdateRequest request) {
        Member member = memberRepository.findById(id);

        if (member == null) {
            throw new NotFoundException(ErrorMessage.MEMBER_NOT_FOUND);
        }


        String password = request.getPassword() != null ?
                request.getPassword() : member.getPassword();
        String phoneNumber = request.getPhoneNumber() != null ?
                request.getPhoneNumber() : member.getPhoneNumber();
        String address = request.getAddress() != null ?
                request.getAddress() : member.getAddress();


        //회원 정수 수정(domain 객체의  메소드 사용)
        member.updateInfo(request.getPassword(), request.getPhoneNumber(), request.getAddress());
    }

    @Transactional
    @Override
    public void deleteMember(Long id) {
        Member member = memberRepository.findById(id);

        if (member == null) {
            throw new NotFoundException(ErrorMessage.MEMBER_NOT_FOUND);
        }
        //repository를 통해 삭제
        memberRepository.deleteById(id);

    }
}
