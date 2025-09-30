package Laboral;

import java.sql.*;

public class NominaDAO {

    public void guardar(String dni, int sueldo) throws SQLException {
        try (Connection c = BaseDatos.get()) {
            try (PreparedStatement up = c.prepareStatement("UPDATE nominas SET sueldo=? WHERE dni=?")) {
                up.setInt(1, sueldo);
                up.setString(2, dni);
                int filas = up.executeUpdate();
                if (filas == 0) {
                    try (PreparedStatement ins = c.prepareStatement("INSERT INTO nominas(dni,sueldo) VALUES(?,?)")) {
                        ins.setString(1, dni);
                        ins.setInt(2, sueldo);
                        ins.executeUpdate();
                    }
                }
            }

        }
    }
}
