package com.example.library.repository;

import com.example.library.entity.Author;
import com.example.library.entity.Book;
import com.example.library.dto.BookAuthorDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class BookRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private BookRepository bookRepository;

    @Test
    public void testFindAllBooksWithAuthor() {
        Author author = new Author("Test Author", "test@example.com");
        entityManager.persist(author);

        Book book = new Book("Test Book", "1234567890", author);
        entityManager.persist(book);
        entityManager.flush();

        List<BookAuthorDto> results = bookRepository.findAllBooksWithAuthor();

        assertThat(results).isNotEmpty();
        assertThat(results.get(0).getTitle()).isEqualTo("Test Book");
        assertThat(results.get(0).getAuthorName()).isEqualTo("Test Author");
    }
}
