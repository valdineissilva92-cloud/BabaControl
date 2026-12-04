package babacontrol;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexão {

    private static final String URL = "jdbc:mysql://localhost:3306/babacontrol";
    private static final String USUARIO = "root";
     private static final String SENHA =
        System.getenv("BABACONTROL_DB_PASSWORD");

    public static Connection conectar() {
        try {
            return DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (SQLException e) {
            System.out.println("Erro ao conectar com o banco de dados: " + e.getMessage());
            return null;
        }
    }
}