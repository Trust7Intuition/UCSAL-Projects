package sip;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class InvestigadorDAO {

    public void listarInvestigadores() {

        String sql = "SELECT id_investigador, nome, cargo, status_cadastro "
                   + "FROM sip.investigador ORDER BY id_investigador";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            System.out.println("\n=== INVESTIGADORES CADASTRADOS ===");

            while (resultado.next()) {

                Investigador investigador = new Investigador(
                    resultado.getInt("id_investigador"),
                    resultado.getString("nome"),
                    resultado.getString("cargo"),
                    resultado.getString("status_cadastro")
                );

                System.out.println("ID: " + investigador.getIdInvestigador());
                System.out.println("Nome: " + investigador.getNome());
                System.out.println("Cargo: " + investigador.getCargo());
                System.out.println("Status: " + investigador.getStatusCadastro());
                System.out.println("--------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar investigadores: " + e.getMessage());
        }
    }
    
    public void cadastrarInvestigador(String nome, String cargo, String status) {

        String sql = "INSERT INTO sip.investigador "
                   + "(nome, cargo, status_cadastro) "
                   + "VALUES (?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, nome);
            stmt.setString(2, cargo);
            stmt.setString(3, status);

            stmt.executeUpdate();

            System.out.println("Investigador cadastrado com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar investigador: " + e.getMessage());
        }
    }

    public void atualizarInvestigador(int id, String cargo, String status) {

        String sql = "UPDATE sip.investigador "
                   + "SET cargo = ?, status_cadastro = ? "
                   + "WHERE id_investigador = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, cargo);
            stmt.setString(2, status);
            stmt.setInt(3, id);

            int linhas = stmt.executeUpdate();

            if (linhas > 0) {
                System.out.println("Investigador atualizado com sucesso!");
            } else {
                System.out.println("Investigador não encontrado.");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar: " + e.getMessage());
        }
    }
    public void excluirInvestigador(int id) {

        String sql = "DELETE FROM sip.investigador "
                   + "WHERE id_investigador = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int linhas = stmt.executeUpdate();

            if (linhas > 0) {
                System.out.println("Investigador excluído com sucesso!");
            } else {
                System.out.println("Investigador não encontrado.");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao excluir: " + e.getMessage());
        }
    }
}
