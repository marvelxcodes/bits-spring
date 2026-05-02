<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<jsp:include page="fragments/header.jsp"/>

<h2>${empty book.id ? 'Add New' : 'Edit'} Book</h2>

<c:if test="${not empty error}">
    <div class="error">${error}</div>
</c:if>

<form action="/books" method="post">
    <input type="hidden" name="id" value="${book.id}"/>
    
    <div class="form-group">
        <label for="title">Title:</label>
        <input type="text" id="title" name="title" value="${book.title}" required/>
    </div>

    <div class="form-group">
        <label for="isbn">ISBN:</label>
        <input type="text" id="isbn" name="isbn" value="${book.isbn}" required/>
    </div>

    <div class="form-group">
        <label for="author">Author:</label>
        <select id="author" name="author.id" required>
            <option value="">-- Select Author --</option>
            <c:forEach var="author" items="${authors}">
                <option value="${author.id}" ${author.id == book.author.id ? 'selected' : ''}>${author.name}</option>
            </c:forEach>
        </select>
    </div>

    <button type="submit" class="btn">Save</button>
    <a href="/books" class="btn" style="background-color: #6c757d;">Cancel</a>
</form>

<jsp:include page="fragments/footer.jsp"/>
