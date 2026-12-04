package sip;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FuncaoCasoDAO {

    public void consultarDiasDesdeAbertura(int idCaso) {

        String sql = "SELECT sip.fn_dias_desde_abertura(?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, idCaso);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    System.out.println(
                        "Dias desde a abertura do caso: "
                        + rs.getInt(1)
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao executar Function: "
                + e.getMessage());
        }
    }
}
