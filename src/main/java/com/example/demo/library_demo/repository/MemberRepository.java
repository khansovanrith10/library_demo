package com.example.demo.library_demo.repository;

import com.example.demo.library_demo.entity.MemberEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<MemberEntity,Long>{

}
