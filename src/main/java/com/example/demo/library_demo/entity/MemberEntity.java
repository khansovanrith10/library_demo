package com.example.demo.library_demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table (name="TBL_MEMEBER")
public class MemberEntity {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name="MEMBER_ID")
    private Long memberId;
    @Column (name="NAME")
    private String name;
    @Column (name="EMAIL")
    private String email;
    public Long getMemberId() {
        return memberId;
    }
    public void setMemberId(Long memberId) {
        this.memberId = memberId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

}
