package sip;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ResumoCasoDAO {

    public void listarResumoCasos() {

        String sql = "SELECT * FROM sip.vw_resumo_casos";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("\n=== RESUMO DOS CASOS ===");

            while (rs.next()) {

                System.out.println("ID: " +
                    rs.getInt(1));

                System.out.println("Caso: " +
                    rs.getString(2));

                System.out.println("Data de abertura: " +
                    rs.getDate(3));

                System.out.println("Status: " +
                    rs.getString(4));

                System.out.println("Investigadores: " +
                    rs.getInt(5));

                System.out.println("Suspeitos: " +
                    rs.getInt(6));

                System.out.println("Vítimas: " +
                    rs.getInt(7));

                System.out.println("Evidências: " +
                    rs.getInt(8));

                System.out.println("--------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao consultar resumo: " +
                e.getMessage());
        }
    }
}
