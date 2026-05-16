package com.portalweb.servlet;

import com.portalweb.util.DatabaseConnection;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String matricula = request.getParameter("matricula");
        String password = request.getParameter("password");

        String sql = "SELECT * FROM usuarios WHERE matricula=? AND password=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, matricula);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                HttpSession session = request.getSession();
                session.setAttribute("id", rs.getInt("id"));
                session.setAttribute("matricula", rs.getString("matricula"));
                session.setAttribute("nombre", rs.getString("nombre"));
                session.setAttribute("rol", rs.getString("rol"));
                session.setAttribute("horario", rs.getString("horario"));
                session.setAttribute("sede", rs.getString("sede"));

                if ("admin".equals(rs.getString("rol"))) {
                    response.sendRedirect("admin.html");
                } else {
                    response.sendRedirect("employee.html");
                }
            } else {
                response.sendRedirect("login.html?error=1");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("login.html?error=2");
        }
    }
}