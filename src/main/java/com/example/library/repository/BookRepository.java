package com.example.library.repository;

import com.example.library.entity.Book;
import com.example.library.dto.BookAuthorDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    @Query("SELECT new com.example.library.dto.BookAuthorDto(b.id, b.title, b.isbn, a.name) " +
           "FROM Book b INNER JOIN b.author a")
    List<BookAuthorDto> findAllBooksWithAuthor();
}
