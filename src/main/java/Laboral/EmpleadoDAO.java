package Laboral;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EmpleadoDAO {

    public void insertar(Empleado e) throws SQLException {
        String sql = "INSERT INTO empleados(dni,nombre,sexo,categoria,anyos) VALUES(?,?,?,?,?)";
        try (Connection c = BaseDatos.get(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, e.dni);
            ps.setString(2, e.nombre);
            ps.setString(3, String.valueOf(Character.toUpperCase(e.sexo)));
            ps.setInt(4, e.getCategoria());
            ps.setInt(5, e.anyos);
            ps.executeUpdate();
        }
    }

    public void actualizar(Empleado e) throws SQLException {
        String sql = "UPDATE empleados SET nombre=?, sexo=?, categoria=?, anyos=? WHERE dni=?";
        try (Connection c = BaseDatos.get(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, e.nombre);
            ps.setString(2, String.valueOf(Character.toUpperCase(e.sexo)));
            ps.setInt(3, e.getCategoria());
            ps.setInt(4, e.anyos);
            ps.setString(5, e.dni);
            ps.executeUpdate();
        }
    }

    public List<Empleado> findAll() throws SQLException {
        String sql = "SELECT dni, nombre, sexo, categoria, anyos FROM empleados ORDER BY nombre";
        try (Connection c = BaseDatos.get();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<Empleado> out = new ArrayList<>();
            while (rs.next()) {
                out.add(new Empleado(
                        rs.getString("nombre"),
                        rs.getString("dni"),
                        rs.getString("sexo").charAt(0),
                        rs.getInt("categoria"),
                        rs.getInt("anyos")
                ));
            }
            return out;
        }
    }

    public Optional<Empleado> findByDni(String dni) throws SQLException {
        String sql = "SELECT nombre, sexo, categoria, anyos FROM empleados WHERE dni=?";
        try (Connection c = BaseDatos.get(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, dni);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return Optional.empty();
                return Optional.of(new Empleado(
                        rs.getString("nombre"),
                        dni,
                        rs.getString("sexo").charAt(0),
                        rs.getInt("categoria"),
                        rs.getInt("anyos")
                ));
            }
        }
    }
}
