package com.portalweb.servlet;

import com.portalweb.util.DatabaseConnection;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;

@WebServlet("/employee-data")
public class EmployeeDataServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("id") == null) {
            response.sendRedirect("login.html");
            return;
        }
        String rol = (String) session.getAttribute("rol");
        if (!"empleado".equals(rol)) {
            response.sendRedirect("login.html");
            return;
        }
        response.setContentType("application/json; charset=UTF-8");
        int id = (int) session.getAttribute("id");
        String sql = "SELECT matricula, nombre, horario, sede FROM usuarios WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String json = String.format("{\"matricula\":\"%s\",\"nombre\":\"%s\",\"horario\":\"%s\",\"sede\":\"%s\"}",
                        rs.getString("matricula"), rs.getString("nombre"),
                        rs.getString("horario"), rs.getString("sede"));
                response.getWriter().write(json);
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}