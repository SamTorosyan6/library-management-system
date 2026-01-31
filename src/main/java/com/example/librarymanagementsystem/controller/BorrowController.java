package com.example.librarymanagementsystem.controller;

import com.example.librarymanagementsystem.model.Book;
import com.example.librarymanagementsystem.model.Member;
import com.example.librarymanagementsystem.repository.MemberRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class BorrowController {

    private final MemberRepository memberRepository;

    @GetMapping("/borrows")
    public String borrows(Model model) {
        List<BorrowRow> rows = new ArrayList<>();

        for (Member m : memberRepository.findAll()) {
            if (m.getBorrowedBooks() == null) continue;

            for (Book b : m.getBorrowedBooks()) {
                rows.add(new BorrowRow(
                        m.getId(),
                        m.getFullName(),
                        b.getId(),
                        b.getTitle(),
                        b.getAuthor()
                ));
            }
        }

        model.addAttribute("borrows", rows);
        return "borrows";
    }

    @Data
    @AllArgsConstructor
    public static class BorrowRow {
        private int memberId;
        private String memberName;
        private int bookId;
        private String bookTitle;
        private String bookAuthor;
    }
}
