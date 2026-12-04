package sip;

import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.SQLException;

public class ProcedureCasoDAO {

    public void atualizarStatusCaso(int idCaso, String novoStatus) {

        String sql = "CALL sip.pr_atualizar_status_caso(?, ?)";

        try (Connection conexao = Conexao.conectar();
             CallableStatement stmt = conexao.prepareCall(sql)) {

            stmt.setInt(1, idCaso);
            stmt.setString(2, novoStatus);

            stmt.execute();

            System.out.println("Status do caso atualizado com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao executar Procedure: "
                + e.getMessage());
        }
    }
}
