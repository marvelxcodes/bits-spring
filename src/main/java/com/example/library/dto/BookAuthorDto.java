package com.example.library.dto;

public class BookAuthorDto {
    private Long bookId;
    private String title;
    private String isbn;
    private String authorName;

    public BookAuthorDto(Long bookId, String title, String isbn, String authorName) {
        this.bookId = bookId;
        this.title = title;
        this.isbn = isbn;
        this.authorName = authorName;
    }

    public Long getBookId() { return bookId; }
    public void setBookId(Long bookId) { this.bookId = bookId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public String getAuthorName() { return authorName; }
    public void setAuthorName(String authorName) { this.authorName = authorName; }
}
