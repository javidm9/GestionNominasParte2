package Laboral;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.sql.*;

//Creo la clase backup para el punto 4.

public final class Backup {
    
    private Backup() {}

 
    public static void exportarEmpleadosTxt(String ruta) {
        String sql = "SELECT nombre, dni, sexo, categoria, anyos FROM empleados ORDER BY nombre";
        try (Connection c = BaseDatos.get();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery();
             BufferedWriter bw = new BufferedWriter(
                     new OutputStreamWriter(new FileOutputStream(ruta), StandardCharsets.UTF_8))) {

            while (rs.next()) {
                bw.write(rs.getString(1) + ";" + rs.getString(2) + ";" + rs.getString(3) + ";" +
                         rs.getInt(4) + ";" + rs.getInt(5));
                bw.newLine();
            }
            System.out.println("Backup TXT -> " + ruta);
        } catch (Exception e) {
            System.out.println("Backup TXT error: " + e.getMessage());
        }
    }

    public static void exportarSueldosDat(String ruta) {
        String sql = "SELECT nombre,dni,sexo,categoria,anyos FROM empleados";
        try (Connection c = BaseDatos.get();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery();
             DataOutputStream dos = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(ruta)))) {

            while (rs.next()) {
                Empleado e = new Empleado(
                        rs.getString(1), rs.getString(2), rs.getString(3).charAt(0),
                        rs.getInt(4), rs.getInt(5));
                int sueldo = Nomina.sueldo(e);
                dos.writeUTF(e.dni);
                dos.writeInt(sueldo);
            }
            System.out.println("Backup DAT -> " + ruta);
        } catch (Exception e) {
            System.out.println("Backup DAT error: " + e.getMessage());
        }
    }
}
