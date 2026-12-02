package school.sptech.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBD {

    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/closet_diary?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Sao_Paulo";
    private static final String DEFAULT_USER = "root";
    private static final String DEFAULT_PASSWORD = "";

    private static String lerConfiguracao(String envVar, String valorPadrao) {
        String valor = System.getenv(envVar);
        return (valor != null && !valor.isBlank()) ? valor : valorPadrao;
    }

    public static Connection getConexao() throws SQLException {
        String url = lerConfiguracao("CLOSET_DB_URL", DEFAULT_URL);
        String user = lerConfiguracao("CLOSET_DB_USER", DEFAULT_USER);
        String password = System.getenv("CLOSET_DB_PASSWORD");
        if (password == null) {
            password = DEFAULT_PASSWORD;
        }
        return DriverManager.getConnection(url, user, password);
    }
}
