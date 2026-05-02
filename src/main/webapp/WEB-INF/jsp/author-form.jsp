<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<jsp:include page="fragments/header.jsp"/>

<h2>${empty author.id ? 'Add New' : 'Edit'} Author</h2>

<c:if test="${not empty error}">
    <div class="error">${error}</div>
</c:if>

<form action="/authors" method="post">
    <input type="hidden" name="id" value="${author.id}"/>
    
    <div class="form-group">
        <label for="name">Name:</label>
        <input type="text" id="name" name="name" value="${author.name}" required/>
    </div>

    <div class="form-group">
        <label for="email">Email:</label>
        <input type="email" id="email" name="email" value="${author.email}" required/>
    </div>

    <button type="submit" class="btn">Save</button>
    <a href="/authors" class="btn" style="background-color: #6c757d;">Cancel</a>
</form>

<jsp:include page="fragments/footer.jsp"/>
