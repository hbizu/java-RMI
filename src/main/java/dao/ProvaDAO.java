package dao;

import java.sql.*;
import java.util.HashMap;
import java.util.Map;

public class ProvaDAO {
    private BaseDeDados bd = new BaseDeDados();

    public Map<Integer, String> buscarGabarito() {
        Map<Integer, String> gabarito = new HashMap<>();

        Connection conn = null;
        try {
            conn = bd.conecta();
            if (conn == null) {
                System.out.println("Conexão nula em buscarGabarito");
                return gabarito;
            }
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT * FROM gabarito")) {

                while (rs.next()) {
                    int id = rs.getInt("id_da_questao");
                    String resposta = rs.getString("resposta_correta");
                    gabarito.put(id, resposta);
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro em buscarGabarito: " + e.getMessage());
            e.printStackTrace();
        } finally {
            bd.desconecta(conn);
        }

        return gabarito;
    }

    public void salvarRespostas(String nome, String[] respostas, int nota) {
        String sql = "INSERT INTO respostas_dos_usuarios (nome_do_usuario, resposta_q1, resposta_q2, resposta_q3, resposta_q4, resposta_q5, nota_final) VALUES (?, ?, ?, ?, ?, ?, ?)";

        Connection conn = null;
        try {
            conn = bd.conecta();
            if (conn == null) {
                System.out.println("Conexão nula em salvarRespostas");
                return;
            }
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {

                pstmt.setString(1, nome);
                for (int i = 0; i < 5; i++) {
                    String resp = respostas[i];
                    if (resp == null) resp = ""; 
                    pstmt.setString(i + 2, resp);
                }
                pstmt.setInt(7, nota);

                System.out.println("Salvando no banco: nome=" + nome + ", respostas=[" +
                        respostas[0] + "," + respostas[1] + "," + respostas[2] + "," +
                        respostas[3] + "," + respostas[4] + "], nota=" + nota);

                pstmt.executeUpdate();
            }
        } catch (SQLException e) {
            System.out.println("Erro em salvarRespostas: " + e.getMessage());
            e.printStackTrace();
        } finally {
            bd.desconecta(conn);
        }
    }
}
