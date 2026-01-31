package com.example.librarymanagementsystem.controller;

import com.example.librarymanagementsystem.model.Book;
import com.example.librarymanagementsystem.model.Member;
import com.example.librarymanagementsystem.repository.BookRepository;
import com.example.librarymanagementsystem.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class MemberController {

    private final MemberRepository memberRepository;
    private final BookRepository bookRepository;

    @GetMapping("/members")
    public String members(Model model) {
        model.addAttribute("members", memberRepository.findAll());
        model.addAttribute("books", bookRepository.findAll());
        return "member"; // ✅ member.html
    }

    @GetMapping("/members/details")
    public String memberDetails(@RequestParam("id") int id, Model model) {
        Member member = memberRepository.findById(id).orElse(null);
        if (member == null) return "redirect:/members";

        model.addAttribute("member", member);
        model.addAttribute("borrowedBooks", member.getBorrowedBooks());
        return "memberDetails";
    }

    @GetMapping("/members/add")
    public String addMember() {
        return "addMember";
    }

    @PostMapping("/members/add")
    public String addMemberPost(@ModelAttribute Member member) {
        if (member.getPhone() == null || member.getPhone().trim().isEmpty()) {
            return "redirect:/members/add";
        }

        member.setRegistrationDate(LocalDateTime.now());
        memberRepository.save(member);
        return "redirect:/members";
    }

    @GetMapping("/members/delete")
    public String deleteMember(@RequestParam("id") int id) {
        memberRepository.deleteById(id);
        return "redirect:/members";
    }

    @PostMapping("/members/borrow")
    public String borrowBook(@RequestParam("memberId") int memberId,
                             @RequestParam("bookId") int bookId) {

        Member member = memberRepository.findById(memberId).orElseThrow();
        Book book = bookRepository.findById(bookId).orElseThrow();

        if (member.getBorrowedBooks() == null) {
            member.setBorrowedBooks(new ArrayList<>());
        }

        member.getBorrowedBooks().add(book);
        memberRepository.save(member);
        return "redirect:/members/details?id=" + memberId;
    }

    @GetMapping("/members/details/delete")
    public String deleteBorrowedBook(@RequestParam("memberId") int memberId,
                                     @RequestParam("bookId") int bookId) {

        Member member = memberRepository.findById(memberId).orElse(null);
        if (member == null) return "redirect:/members";

        List<Book> borrowedBooks = member.getBorrowedBooks();
        if (borrowedBooks != null) {
            borrowedBooks.removeIf(b -> b.getId() == bookId);
            member.setBorrowedBooks(borrowedBooks);
            memberRepository.save(member);
        }
        return "redirect:/members/details?id=" + memberId;
    }
}
