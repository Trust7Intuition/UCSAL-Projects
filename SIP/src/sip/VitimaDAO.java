
package sip;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class VitimaDAO {

    public void cadastrarVitima(String nome, String cpf, String contato) {

        String sql = "INSERT INTO sip.vitima (nome, cpf, contato) "
                   + "VALUES (?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, nome);
            stmt.setString(2, cpf);
            stmt.setString(3, contato);

            stmt.executeUpdate();

            System.out.println("Vítima cadastrada com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar vítima: " + e.getMessage());
        }
    }

    public void listarVitimas() {

        String sql = "SELECT id_vitima, nome, cpf, contato "
                   + "FROM sip.vitima ORDER BY id_vitima";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            System.out.println("\n=== VÍTIMAS CADASTRADAS ===");

            while (resultado.next()) {

                Vitima vitima = new Vitima(
                    resultado.getInt("id_vitima"),
                    resultado.getString("nome"),
                    resultado.getString("cpf"),
                    resultado.getString("contato")
                );

                System.out.println("ID: " + vitima.getIdVitima());
                System.out.println("Nome: " + vitima.getNome());
                System.out.println("CPF: " + vitima.getCpf());
                System.out.println("Contato: " + vitima.getContato());
                System.out.println("--------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar vítimas: " + e.getMessage());
        }
    }

    public void atualizarVitima(int id, String nome, String cpf, String contato) {

        String sql = "UPDATE sip.vitima "
                   + "SET nome = ?, cpf = ?, contato = ? "
                   + "WHERE id_vitima = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, nome);
            stmt.setString(2, cpf);
            stmt.setString(3, contato);
            stmt.setInt(4, id);

            int linhas = stmt.executeUpdate();

            if (linhas > 0) {
                System.out.println("Vítima atualizada com sucesso!");
            } else {
                System.out.println("Vítima não encontrada.");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar vítima: " + e.getMessage());
        }
    }

    public void excluirVitima(int id) {

        String sql = "DELETE FROM sip.vitima WHERE id_vitima = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int linhas = stmt.executeUpdate();

            if (linhas > 0) {
                System.out.println("Vítima excluída com sucesso!");
            } else {
                System.out.println("Vítima não encontrada.");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao excluir vítima: " + e.getMessage());
            System.out.println("Verifique se ela está associada a algum caso.");
        }
    }
}
