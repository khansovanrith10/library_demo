package com.example.demo.library_demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.library_demo.entity.MemberEntity;
import com.example.demo.library_demo.repository.MemberRepository;
import com.example.demo.library_demo.service.MemberService;

@RestController 
@RequestMapping ("/member")
public class MemberController {
    private final MemberRepository memberRepository;
    public MemberController(MemberRepository memberRepository){
        this.memberRepository = memberRepository;
    }
    @PostMapping 
    public MemberEntity savMember(
        @RequestBody MemberEntity member
    ){
        return this.memberRepository.save(member);
    }

}
