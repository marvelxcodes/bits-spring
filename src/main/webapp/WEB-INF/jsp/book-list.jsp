<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<jsp:include page="fragments/header.jsp"/>

<h2>Book List</h2>
<a href="/books/new" class="btn">Add New Book</a>

<table>
    <thead>
        <tr>
            <th>ID</th>
            <th>Title</th>
            <th>ISBN</th>
            <th>Author Name</th>
            <th>Action</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="book" items="${books}">
            <tr>
                <td>${book.bookId}</td>
                <td>${book.title}</td>
                <td>${book.isbn}</td>
                <td>${book.authorName}</td>
                <td><a href="/books/edit/${book.bookId}">Edit</a></td>
            </tr>
        </c:forEach>
    </tbody>
</table>

<jsp:include page="fragments/footer.jsp"/>
