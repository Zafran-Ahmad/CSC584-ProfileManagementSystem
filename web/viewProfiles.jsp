<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="com.profile.model.ProfileBean"%>
<!DOCTYPE html>
<html>
<head>
    <title>All Student Profiles</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">
<div class="container mt-5">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h3>Student Profiles</h3>
        <a href="index.html" class="btn btn-success">+ New Profile</a>
    </div>

    <form action="ProfileServlet" method="GET" class="row g-2 mb-4">
        <input type="hidden" name="action" value="search">
        <div class="col-md-4">
            <input type="text" name="keyword" class="form-control" placeholder="Search by Student ID or Name...">
        </div>
        <div class="col-auto">
            <button type="submit" class="btn btn-primary">Search</button>
        </div>
        <div class="col-auto">
            <a href="ProfileServlet?action=list" class="btn btn-outline-secondary">Reset</a>
        </div>
    </form>

    <div class="table-responsive bg-white shadow-sm rounded">
        <table class="table table-hover mb-0">
            <thead class="table-dark">
                <tr>
                    <th>Student ID</th>
                    <th>Name</th>
                    <th>Programme</th>
                    <th>Email</th>
                    <th>Hobbies</th>
                    <th>Introduction</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
            <%
                List<ProfileBean> list = (List<ProfileBean>) request.getAttribute("profileList");
                if (list != null && !list.isEmpty()) {
                    for (ProfileBean p : list) {
            %>
                <tr>
                    <td><%= p.getStudentID() %></td>
                    <td><%= p.getName() %></td>
                    <td><%= p.getProgramme() %></td>
                    <td><%= p.getEmail() %></td>
                    <td><%= p.getHobbies() %></td>
                    <td><%= p.getIntroduction() %></td>
                    <td>
                        <a href="ProfileServlet?action=delete&studentID=<%= p.getStudentID() %>"
                           class="btn btn-danger btn-sm"
                           onclick="return confirm('Delete this profile?');">Delete</a>
                    </td>
                </tr>
            <%
                    }
                } else {
            %>
                <tr>
                    <td colspan="7" class="text-center py-3">No profiles found.</td>
                </tr>
            <%
                }
            %>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>