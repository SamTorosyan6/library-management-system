package com.example.librarymanagementsystem.repository;

import com.example.librarymanagementsystem.model.Borrow;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BorrowRepository extends JpaRepository<Borrow, Integer> {
    List<Borrow> findAllByMemberId(int memberId);
}
