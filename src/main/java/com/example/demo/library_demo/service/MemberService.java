
package com.example.demo.library_demo.service;
import org.springframework.stereotype.Service;

import com.example.demo.library_demo.entity.MemberEntity;
import com.example.demo.library_demo.repository.MemberRepository;
@Service 
public class MemberService {
    private  final MemberRepository memberRepository;
    public MemberService(MemberRepository memberRepository){
        this.memberRepository = memberRepository;
    }
    public MemberRepository save(MemberEntity member){
        return (MemberRepository) memberRepository.save(member);
    }



}
