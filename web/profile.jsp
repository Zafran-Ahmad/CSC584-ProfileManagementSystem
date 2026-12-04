<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.profile.model.ProfileBean"%>
<%
    ProfileBean p = (ProfileBean) request.getAttribute("profile");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Profile Saved</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">
<div class="container mt-5" style="max-width: 600px;">
    <div class="alert alert-success">Profile saved successfully!</div>
    <div class="card shadow-sm">
        <div class="card-header bg-dark text-white">Submitted Profile Details</div>
        <div class="card-body">
            <% if (p != null) { %>
                <p><strong>Student ID:</strong> <%= p.getStudentID() %></p>
                <p><strong>Name:</strong> <%= p.getName() %></p>
                <p><strong>Programme:</strong> <%= p.getProgramme() %></p>
                <p><strong>Email:</strong> <%= p.getEmail() %></p>
                <p><strong>Hobbies:</strong> <%= p.getHobbies() %></p>
                <p><strong>Introduction:</strong> <%= p.getIntroduction() %></p>
            <% } %>
            <a href="index.html" class="btn btn-secondary">Add Another</a>
            <a href="ProfileServlet?action=list" class="btn btn-primary">View All Profiles</a>
        </div>
    </div>
</div>
</body>
</html>