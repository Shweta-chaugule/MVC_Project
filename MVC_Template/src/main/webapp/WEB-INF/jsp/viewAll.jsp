<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Employee Management</title>
</head>
<body>

<h2>${employee.id != null ? 'Update Employee' : 'Add New Employee'}</h2>

<!-- Add / Update Form -->
<form action="${employee.id != null ? 'updateUser' : 'addUser'}" method="post">
    <!-- hidden field for ID (only if updating) -->
    <c:if test="${employee.id != null}">
        <input type="hidden" name="id" value="${employee.id}" />
    </c:if>

    Name: <input type="text" name="name" value="${employee.name}" required /><br><br>
    Salary: <input type="text" name="sal" value="${employee.sal}" required /><br><br>

    <button type="submit">${employee.id != null ? 'Update' : 'Add'}</button>
</form>

<hr>

<h2>Employee List</h2>
<table border="1" cellpadding="7">
    <thead>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Salary</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="emp" items="${emplist}">
            <tr>
                <td>${emp.id}</td>
                <td>${emp.name}</td>
                <td>${emp.sal}</td>
               
            </tr>
        </c:forEach>
    </tbody>
</table>

</body>
</html>
