package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DAOFactory {
    private static final String URL = "jdbc:mysql://localhost:3306/estudantil?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = ""; // altere conforme seu ambiente

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Erro crítico: Driver do MySQL não foi encontrado no classpath!", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static RotaDAO getRotaDAO() {
        return new JDBCRotaDAO();
    }

    public static VeiculoDAO getVeiculoDAO() {
        return new JDBCVeiculoDAO();
    }
}