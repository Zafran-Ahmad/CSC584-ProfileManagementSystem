package com.profile.controller;

import com.profile.model.ProfileBean;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ProfileServlet", urlPatterns = {"/ProfileServlet"})
public class ProfileServlet extends HttpServlet {

    private final String DB_URL = "jdbc:derby://localhost:1527/StudentProfilesDB";
    private final String DB_USER = "app";
    private final String DB_PASS = "app";

    private Connection getConnection() throws Exception {
        Class.forName("org.apache.derby.jdbc.ClientDriver");
        Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
        try (Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(
                "CREATE TABLE APP.Profile (" +
                "studentID VARCHAR(20) PRIMARY KEY, " +
                "name VARCHAR(100), " +
                "programme VARCHAR(100), " +
                "email VARCHAR(100), " +
                "hobbies VARCHAR(255), " +
                "introduction VARCHAR(500))"
            );
        } catch (SQLException e) {
            if (!"X0Y32".equals(e.getSQLState())) {
                throw e;
            }
        }
        return conn;
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String studentID = request.getParameter("studentID");
        String name = request.getParameter("name");
        String programme = request.getParameter("programme");
        String email = request.getParameter("email");
        String hobbies = request.getParameter("hobbies");
        String introduction = request.getParameter("introduction");

        ProfileBean profile = new ProfileBean(studentID, name, programme, email, hobbies, introduction);
        String sql = "INSERT INTO APP.Profile (studentID, name, programme, email, hobbies, introduction) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, profile.getStudentID());
            ps.setString(2, profile.getName());
            ps.setString(3, profile.getProgramme());
            ps.setString(4, profile.getEmail());
            ps.setString(5, profile.getHobbies());
            ps.setString(6, profile.getIntroduction());
            ps.executeUpdate();

            request.setAttribute("profile", profile);
            request.getRequestDispatcher("profile.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException("Database Insert Error: " + e.getMessage(), e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

        try (Connection conn = getConnection()) {
            if ("delete".equals(action)) {
                String id = request.getParameter("studentID");
                try (PreparedStatement ps = conn.prepareStatement("DELETE FROM APP.Profile WHERE studentID = ?")) {
                    ps.setString(1, id);
                    ps.executeUpdate();
                }
                response.sendRedirect("ProfileServlet?action=list");
                return;
            }

            List<ProfileBean> profileList = new ArrayList<>();
            String keyword = request.getParameter("keyword");
            PreparedStatement ps;

            if ("search".equals(action) && keyword != null && !keyword.trim().isEmpty()) {
                ps = conn.prepareStatement("SELECT * FROM APP.Profile WHERE LOWER(studentID) LIKE ? OR LOWER(name) LIKE ?");
                String searchPattern = "%" + keyword.trim().toLowerCase() + "%";
                ps.setString(1, searchPattern);
                ps.setString(2, searchPattern);
            } else {
                ps = conn.prepareStatement("SELECT * FROM APP.Profile");
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    profileList.add(new ProfileBean(
                        rs.getString("studentID"),
                        rs.getString("name"),
                        rs.getString("programme"),
                        rs.getString("email"),
                        rs.getString("hobbies"),
                        rs.getString("introduction")
                    ));
                }
            }
            ps.close();

            request.setAttribute("profileList", profileList);
            request.getRequestDispatcher("viewProfiles.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException("Database Retrieval Error: " + e.getMessage(), e);
        }
    }
}