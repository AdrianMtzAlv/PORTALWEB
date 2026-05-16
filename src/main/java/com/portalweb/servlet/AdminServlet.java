package com.portalweb.servlet;

import com.portalweb.util.DatabaseConnection;
import com.portalweb.model.Employee;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("application/json; charset=UTF-8");
        List<Employee> empleados = new ArrayList<>();
        String sql = "SELECT id, matricula, nombre, rol, horario, sede FROM usuarios WHERE rol='empleado'";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Employee emp = new Employee();
                emp.setId(rs.getInt("id"));
                emp.setMatricula(rs.getString("matricula"));
                emp.setNombre(rs.getString("nombre"));
                emp.setRol(rs.getString("rol"));
                emp.setHorario(rs.getString("horario"));
                emp.setSede(rs.getString("sede"));
                empleados.add(emp);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < empleados.size(); i++) {
            Employee e = empleados.get(i);
            json.append("{")
                .append("\"id\":").append(e.getId()).append(",")
                .append("\"matricula\":\"").append(e.getMatricula()).append("\",")
                .append("\"nombre\":\"").append(e.getNombre()).append("\",")
                .append("\"rol\":\"").append(e.getRol()).append("\",")
                .append("\"horario\":\"").append(e.getHorario()).append("\",")
                .append("\"sede\":\"").append(e.getSede()).append("\"")
                .append("}");
            if (i < empleados.size() - 1) json.append(",");
        }
        json.append("]");
        response.getWriter().write(json.toString());
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        try (Connection conn = DatabaseConnection.getConnection()) {
            if ("create".equals(action)) {
                String matricula = request.getParameter("matricula");
                String nombre = request.getParameter("nombre");
                String password = request.getParameter("password");
                String horario = request.getParameter("horario");
                String sede = request.getParameter("sede");
                String sql = "INSERT INTO usuarios (matricula, nombre, password, rol, horario, sede) VALUES (?,?,?,'empleado',?,?)";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, matricula);
                ps.setString(2, nombre);
                ps.setString(3, password);
                ps.setString(4, horario);
                ps.setString(5, sede);
                ps.executeUpdate();
            } else if ("update".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                String nombre = request.getParameter("nombre");
                String horario = request.getParameter("horario");
                String sede = request.getParameter("sede");
                String sql = "UPDATE usuarios SET nombre=?, horario=?, sede=? WHERE id=? AND rol='empleado'";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, nombre);
                ps.setString(2, horario);
                ps.setString(3, sede);
                ps.setInt(4, id);
                ps.executeUpdate();
            } else if ("delete".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                String sql = "DELETE FROM usuarios WHERE id=? AND rol='empleado'";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setInt(1, id);
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        response.sendRedirect("admin.html");
    }
}