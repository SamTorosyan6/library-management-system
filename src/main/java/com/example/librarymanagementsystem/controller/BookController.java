package com.example.librarymanagementsystem.controller;

import com.example.librarymanagementsystem.model.Book;
import com.example.librarymanagementsystem.repository.BookRepository;
import com.example.librarymanagementsystem.repository.CategoryRepository;
import com.example.librarymanagementsystem.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class BookController {

    private final BookRepository bookRepository;
    private final CategoryRepository categoryRepository;
    private final MemberRepository memberRepository;

    @GetMapping("/books")
    public String books(Model model) {
        model.addAttribute("books", bookRepository.findAll());
        model.addAttribute("categories", categoryRepository.findAll());
        model.addAttribute("members", memberRepository.findAll());
        return "book";
    }

    @GetMapping("/books/filter")
    public String filterBooks(@RequestParam("categories") int categoryId, Model model) {
        model.addAttribute("books", bookRepository.findAllByCategoryId(categoryId));
        model.addAttribute("categories", categoryRepository.findAll());
        return "book";
    }

    @GetMapping("/books/add")
    public String addBook(ModelMap modelMap) {
        modelMap.addAttribute("categories", categoryRepository.findAll());
        return "addBook";
    }

    @PostMapping("/books/add")
    public String addBookPost(@ModelAttribute Book book) {
        bookRepository.save(book);
        return "redirect:/books";
    }

    @GetMapping("/books/delete")
    public String deleteBook(@RequestParam("id") int id) {
        bookRepository.deleteById(id);
        return "redirect:/books";
    }

    @GetMapping("/books/search")
    public String searchBooks(@RequestParam("search") String search, Model model) {
        model.addAttribute("books", bookRepository.findAllByTitleContainingIgnoreCase(search));
        model.addAttribute("categories", categoryRepository.findAll());
        return "book";
    }

    @PostMapping("/books/borrow")
    public String borrowFromBooks(@RequestParam("memberId") int memberId,
                                  @RequestParam("bookId") int bookId) {

        var member = memberRepository.findById(memberId).orElseThrow();
        var book = bookRepository.findById(bookId).orElseThrow();

        if (member.getBorrowedBooks() != null && !member.getBorrowedBooks().contains(book)) {
            member.getBorrowedBooks().add(book);
            memberRepository.save(member);
        }

        return "redirect:/books";
    }

}
