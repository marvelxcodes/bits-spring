package com.example.library.service;

import com.example.library.entity.Author;
import com.example.library.entity.Book;
import com.example.library.dto.BookAuthorDto;

import java.util.List;
import java.util.Optional;

public interface LibraryService {
    List<Author> getAllAuthors();
    Author getAuthorById(Long id);
    Author saveAuthor(Author author);

    List<Book> getAllBooks();
    List<BookAuthorDto> getAllBooksWithAuthorDetails();
    Book getBookById(Long id);
    Book saveBook(Book book);

    void populateDatabase();
}
