package com.example.library.controller;

import com.example.library.entity.Author;
import com.example.library.entity.Book;
import com.example.library.service.LibraryService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LibraryController {

    private final LibraryService libraryService;

    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/books";
    }

    // --- Book Operations ---

    @GetMapping("/books")
    public String listBooks(Model model) {
        model.addAttribute("books", libraryService.getAllBooksWithAuthorDetails());
        return "book-list";
    }

    @GetMapping("/books/new")
    public String showAddBookForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("authors", libraryService.getAllAuthors());
        return "book-form";
    }

    @PostMapping("/books")
    public String saveBook(@ModelAttribute("book") Book book, Model model) {
        try {
            libraryService.saveBook(book);
            return "redirect:/books";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("error", "Integrity violation: Ensure ISBN is unique and an Author is selected.");
            model.addAttribute("authors", libraryService.getAllAuthors());
            return "book-form";
        } catch (Exception e) {
            model.addAttribute("error", "An error occurred while saving the book.");
            model.addAttribute("authors", libraryService.getAllAuthors());
            return "book-form";
        }
    }

    @GetMapping("/books/edit/{id}")
    public String showUpdateBookForm(@PathVariable("id") Long id, Model model) {
        Book book = libraryService.getBookById(id);
        if (book == null) {
            return "redirect:/books";
        }
        model.addAttribute("book", book);
        model.addAttribute("authors", libraryService.getAllAuthors());
        return "book-form";
    }

    // --- Author Operations ---

    @GetMapping("/authors")
    public String listAuthors(Model model) {
        model.addAttribute("authors", libraryService.getAllAuthors());
        return "author-list";
    }

    @GetMapping("/authors/new")
    public String showAddAuthorForm(Model model) {
        model.addAttribute("author", new Author());
        return "author-form";
    }

    @PostMapping("/authors")
    public String saveAuthor(@ModelAttribute("author") Author author, Model model) {
        try {
            libraryService.saveAuthor(author);
            return "redirect:/authors";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("error", "Integrity violation: Ensure Author name is unique.");
            return "author-form";
        } catch (Exception e) {
            model.addAttribute("error", "An error occurred while saving the author.");
            return "author-form";
        }
    }

    @GetMapping("/authors/edit/{id}")
    public String showUpdateAuthorForm(@PathVariable("id") Long id, Model model) {
        Author author = libraryService.getAuthorById(id);
        if (author == null) {
            return "redirect:/authors";
        }
        model.addAttribute("author", author);
        return "author-form";
    }
}
