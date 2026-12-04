
package sip;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CasoSuspeitoDAO {

    public void cadastrarSuspeitoPorCaso(int idCaso, int idSuspeito,
                                         String status) {

        String sql = "INSERT INTO sip.caso_suspeito "
                   + "(id_caso, id_suspeito, status_investigacao) "
                   + "VALUES (?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, idCaso);
            stmt.setInt(2, idSuspeito);
            stmt.setString(3, status);

            stmt.executeUpdate();

            System.out.println("Suspeito associado ao caso com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar associação: " + e.getMessage());
        }
    }

    public void listarSuspeitosPorCaso() {

        String sql = "SELECT cs.id_caso, c.titulo AS caso, "
                   + "cs.id_suspeito, s.nome AS suspeito, "
                   + "cs.status_investigacao "
                   + "FROM sip.caso_suspeito cs "
                   + "INNER JOIN sip.caso c "
                   + "ON cs.id_caso = c.id_caso "
                   + "INNER JOIN sip.suspeito s "
                   + "ON cs.id_suspeito = s.id_suspeito "
                   + "ORDER BY cs.id_caso, cs.id_suspeito";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            System.out.println("\n=== SUSPEITOS POR CASO ===");

            while (resultado.next()) {

                CasoSuspeito casoSuspeito = new CasoSuspeito(
                    resultado.getInt("id_caso"),
                    resultado.getInt("id_suspeito"),
                    resultado.getString("status_investigacao")
                );

                System.out.println("ID do caso: "
                    + resultado.getInt("id_caso"));

                System.out.println("Caso: "
                    + resultado.getString("caso"));

                System.out.println("ID do suspeito: "
                    + resultado.getInt("id_suspeito"));

                System.out.println("Suspeito: "
                    + resultado.getString("suspeito"));

                System.out.println("Status: "
                    + casoSuspeito.getStatusInvestigacao());

                System.out.println("--------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar suspeitos por caso: "
                + e.getMessage());
        }
    }

    public void atualizarStatusInvestigacao(int idCaso, int idSuspeito,
                                            String novoStatus) {

        String sql = "UPDATE sip.caso_suspeito "
                   + "SET status_investigacao = ? "
                   + "WHERE id_caso = ? AND id_suspeito = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, novoStatus);
            stmt.setInt(2, idCaso);
            stmt.setInt(3, idSuspeito);

            int linhas = stmt.executeUpdate();

            if (linhas > 0) {
                System.out.println("Status da investigação atualizado!");
            } else {
                System.out.println("Associação não encontrada.");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar status: " + e.getMessage());
        }
    }
}
