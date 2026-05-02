<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<jsp:include page="fragments/header.jsp"/>

<h2>Author List</h2>
<a href="/authors/new" class="btn">Add New Author</a>

<table>
    <thead>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Action</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="author" items="${authors}">
            <tr>
                <td>${author.id}</td>
                <td>${author.name}</td>
                <td>${author.email}</td>
                <td><a href="/authors/edit/${author.id}">Edit</a></td>
            </tr>
        </c:forEach>
    </tbody>
</table>

<jsp:include page="fragments/footer.jsp"/>
