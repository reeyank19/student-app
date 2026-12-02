<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.college.model.Student" %>
<% Student student = (Student) request.getAttribute("student"); %>
<!DOCTYPE html><html><head><title>Registration Successful</title><link rel="stylesheet" href="${pageContext.request.contextPath}/style.css"></head><body><main class="card"><h1>Registration Successful!</h1><p>Student has been registered.</p><p><b>Name:</b> <%= student.getName() %></p><p><b>Email:</b> <%= student.getEmail() %></p><p><b>Course:</b> <%= student.getCourse() %></p><a href="register.jsp">Register another student</a> | <a href="index.jsp">Home</a></main></body></html>
