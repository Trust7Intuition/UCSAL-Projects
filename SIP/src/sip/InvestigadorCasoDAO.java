
package sip;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class InvestigadorCasoDAO {

    public void cadastrarAssociacao(int idInvestigador, int idCaso,
                                    LocalDate dataAtribuicao) {

        String sql = "INSERT INTO sip.investigador_caso "
                   + "(id_investigador, id_caso, data_atribuicao) "
                   + "VALUES (?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, idInvestigador);
            stmt.setInt(2, idCaso);
            stmt.setDate(3, java.sql.Date.valueOf(dataAtribuicao));

            stmt.executeUpdate();

            System.out.println("Associação cadastrada com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar associação: " + e.getMessage());
        }
    }

    public void listarAssociacoes() {

        String sql = "SELECT ic.id_investigador, i.nome AS investigador, "
                   + "ic.id_caso, c.titulo AS caso, ic.data_atribuicao "
                   + "FROM sip.investigador_caso ic "
                   + "INNER JOIN sip.investigador i "
                   + "ON ic.id_investigador = i.id_investigador "
                   + "INNER JOIN sip.caso c "
                   + "ON ic.id_caso = c.id_caso "
                   + "ORDER BY ic.id_caso, ic.id_investigador";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            System.out.println("\n=== INVESTIGADORES POR CASO ===");

            while (resultado.next()) {

                System.out.println("ID do investigador: "
                    + resultado.getInt("id_investigador"));

                System.out.println("Investigador: "
                    + resultado.getString("investigador"));

                System.out.println("ID do caso: "
                    + resultado.getInt("id_caso"));

                System.out.println("Caso: "
                    + resultado.getString("caso"));

                System.out.println("Data da atribuição: "
                    + resultado.getDate("data_atribuicao"));

                System.out.println("--------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar associações: " + e.getMessage());
        }
    }

    public void excluirAssociacao(int idInvestigador, int idCaso) {

        String sql = "DELETE FROM sip.investigador_caso "
                   + "WHERE id_investigador = ? AND id_caso = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, idInvestigador);
            stmt.setInt(2, idCaso);

            int linhas = stmt.executeUpdate();

            if (linhas > 0) {
                System.out.println("Associação excluída com sucesso!");
            } else {
                System.out.println("Associação não encontrada.");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao excluir associação: " + e.getMessage());
        }
    }
}
