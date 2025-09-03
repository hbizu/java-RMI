package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class BaseDeDados {

    private Connection conexao;
    
    public Connection conecta() {
        try {
            conexao = DriverManager.getConnection("jdbc:mysql://localhost:3306/tp1_ppd", "root", "");
            return conexao;
        } catch (SQLException e) {
            System.out.println("Erro ao conectar ao banco de dados: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    public void desconecta(Connection conexao) {
        try {
            if (conexao != null && !conexao.isClosed()) {
                conexao.close();
            }
        } catch (SQLException e) {
            System.out.println("Erro ao desconectar do banco de dados: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
