# Spring Boot Application: Library Management System

## Overview
This application is a Library Management System built using Spring Boot. It manages two main entities: `Author` and `Book`. It supports creating, reading, and updating operations for both entities through a web interface.

## Entity Relationship Design
The database consists of two tables: `authors` and `books`.
- **Author Entity**: Represents an author with an `id`, `name`, and `email`.
- **Book Entity**: Represents a book with an `id`, `title`, `isbn`, and an `author`.

**Relationship**: One-to-Many (`@OneToMany`)
- An `Author` can write multiple `Book`s.
- A `Book` is written by a single `Author` (`@ManyToOne`).
- This relationship is mapped in the database using an `author_id` foreign key in the `books` table.

## Implementation Details

### Database Population
The database is an in-memory H2 database. To populate it with 10 sample rows, a `DatabaseSeeder` component implementing `CommandLineRunner` is utilized. It calls the `LibraryService.populateDatabase()` method upon application startup, creating 10 sample authors and assigning them 10 corresponding books.

### Create Operation
- **Form**: JSP pages (`book-form.jsp` and `author-form.jsp`) are implemented with HTML forms targeting the `POST` endpoints.
- **Controller**: Methods `saveBook` and `saveAuthor` in `LibraryController.java` handle the POST requests using `@ModelAttribute`.
- **Exception Handling**: Data integrity violations (e.g., duplicate ISBNs or names) are caught using `DataIntegrityViolationException`, and friendly error messages are returned to the user in the form view.

### Read Operation
- **View**: `book-list.jsp` and `author-list.jsp` display lists of entities using JSTL (`<c:forEach>`) in an HTML table.
- **Controller**: Methods `listBooks` and `listAuthors` fetch the data from the `LibraryService` and add it to the Spring MVC `Model`.
- **Custom Query**: The `BookRepository` interface defines a custom query method to fetch books along with their author names using an inner join:
  ```java
  @Query("SELECT new com.example.library.dto.BookAuthorDto(b.id, b.title, b.isbn, a.name) " +
         "FROM Book b INNER JOIN b.author a")
  List<BookAuthorDto> findAllBooksWithAuthor();
  ```

### Update Operation
- **Controller**: Methods `showUpdateBookForm` and `showUpdateAuthorForm` capture the entity `id` from the URL (`@PathVariable`), fetch the existing data via the service, and populate the same form views used for creation.
- **Form**: The `id` is passed as a hidden field in the form. Upon submission, Spring Data JPA's `save` method updates the existing record because the `id` is provided.

## Screenshots
*(Please add your screenshots here after running the application locally)*
- **Book List View**: [Insert Screenshot Here]
- **Add/Edit Book Form**: [Insert Screenshot Here]
- **Author List View**: [Insert Screenshot Here]
- **Add/Edit Author Form**: [Insert Screenshot Here]

## Challenges Faced and Solutions
1. **Handling Foreign Key Constraints on UI**: 
   - *Challenge*: When creating a book, an author must be selected. Ensuring the author list is passed to the view efficiently.
   - *Solution*: Pre-fetched the list of authors in the controller and passed it to the model. Used a `<select>` dropdown in the JSP to bind the selected `author.id` seamlessly to the `Book` entity during form submission.
2. **Returning Specific Fields from Inner Join**:
   - *Challenge*: Directly returning entities from an inner join query can lead to N+1 query problems or recursive JSON parsing issues (if using REST).
   - *Solution*: Created a custom DTO (`BookAuthorDto`) and mapped the exact fields required for the view directly inside the JPQL `@Query`. This optimized the data retrieval for the `book-list.jsp` view.

## Github URL
*(Replace this text with your actual GitHub repository URL before submission)*
- **GitHub Repository**: `https://github.com/your-username/library-management-system`
