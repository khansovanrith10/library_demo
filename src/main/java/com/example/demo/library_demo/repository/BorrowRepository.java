package com.example.demo.library_demo.repository;

import com.example.demo.library_demo.entity.BorrowBookEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BorrowRepository extends  JpaRepository<BorrowBookEntity,Long>{

}
