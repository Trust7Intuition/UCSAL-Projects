
package sip;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class EvidenciaDAO {

    public void cadastrarEvidencia(String codigo, String descricao,
                                   LocalDate dataColeta, int idCaso) {

        String sql = "INSERT INTO sip.evidencia "
                   + "(codigo_tombamento, descricao, data_coleta, id_caso) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, codigo);
            stmt.setString(2, descricao);
            stmt.setDate(3, java.sql.Date.valueOf(dataColeta));
            stmt.setInt(4, idCaso);

            stmt.executeUpdate();

            System.out.println("Evidência cadastrada com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar evidência: " + e.getMessage());
        }
    }

    public void listarEvidencias() {

        String sql = "SELECT id_evidencia, codigo_tombamento, "
                   + "descricao, data_coleta, id_caso "
                   + "FROM sip.evidencia ORDER BY id_evidencia";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            System.out.println("\n=== EVIDÊNCIAS CADASTRADAS ===");

            while (resultado.next()) {

                Evidencia evidencia = new Evidencia(
                    resultado.getInt("id_evidencia"),
                    resultado.getString("codigo_tombamento"),
                    resultado.getString("descricao"),
                    resultado.getDate("data_coleta").toLocalDate(),
                    resultado.getInt("id_caso")
                );

                System.out.println("ID: " + evidencia.getIdEvidencia());
                System.out.println("Código: " + evidencia.getCodigoTombamento());
                System.out.println("Descrição: " + evidencia.getDescricao());
                System.out.println("Data da coleta: " + evidencia.getDataColeta());
                System.out.println("ID do caso: " + evidencia.getIdCaso());
                System.out.println("--------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar evidências: " + e.getMessage());
        }
    }

    public void atualizarEvidencia(int id, String codigo, String descricao,
                                   LocalDate dataColeta, int idCaso) {

        String sql = "UPDATE sip.evidencia "
                   + "SET codigo_tombamento = ?, descricao = ?, "
                   + "data_coleta = ?, id_caso = ? "
                   + "WHERE id_evidencia = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, codigo);
            stmt.setString(2, descricao);
            stmt.setDate(3, java.sql.Date.valueOf(dataColeta));
            stmt.setInt(4, idCaso);
            stmt.setInt(5, id);

            int linhas = stmt.executeUpdate();

            if (linhas > 0) {
                System.out.println("Evidência atualizada com sucesso!");
            } else {
                System.out.println("Evidência não encontrada.");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar evidência: " + e.getMessage());
        }
    }

    public void excluirEvidencia(int id) {

        String sql = "DELETE FROM sip.evidencia WHERE id_evidencia = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int linhas = stmt.executeUpdate();

            if (linhas > 0) {
                System.out.println("Evidência excluída com sucesso!");
            } else {
                System.out.println("Evidência não encontrada.");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao excluir evidência: " + e.getMessage());
        }
    }
}
