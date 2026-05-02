package com.example.library.service;

import com.example.library.entity.Author;
import com.example.library.entity.Book;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

public class LibraryServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private LibraryServiceImpl libraryService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testSaveBook() {
        Author author = new Author("John Doe", "john@example.com");
        author.setId(1L);
        Book book = new Book("Spring Boot in Action", "111-222-333", author);
        
        when(bookRepository.save(book)).thenReturn(book);

        Book savedBook = libraryService.saveBook(book);

        assertThat(savedBook).isNotNull();
        assertThat(savedBook.getTitle()).isEqualTo("Spring Boot in Action");
        verify(bookRepository, times(1)).save(book);
    }

    @Test
    public void testGetAllAuthors() {
        Author author1 = new Author("John Doe", "john@example.com");
        Author author2 = new Author("Jane Doe", "jane@example.com");
        
        when(authorRepository.findAll()).thenReturn(Arrays.asList(author1, author2));

        List<Author> authors = libraryService.getAllAuthors();

        assertThat(authors).hasSize(2);
        verify(authorRepository, times(1)).findAll();
    }
}
