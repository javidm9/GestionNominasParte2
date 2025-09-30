package Laboral;

import java.sql.*;

public final class BaseDatos {

    private static final String URL = "jdbc:mariadb://127.0.0.1:3306/nominas?useSSL=false";
    private static final String USER = "nominas_user"; // o root
    private static final String PASS = "nominas_pass";

    private BaseDatos() {
    }

    public static Connection get() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
