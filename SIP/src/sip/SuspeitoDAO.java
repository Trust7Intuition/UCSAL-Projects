
package sip;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class SuspeitoDAO {

    public void listarSuspeitos() {

        String sql = "SELECT id_suspeito, nome, cpf, data_nascimento "
                   + "FROM sip.suspeito ORDER BY id_suspeito";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            System.out.println("\n=== SUSPEITOS CADASTRADOS ===");

            while (resultado.next()) {

                Suspeito suspeito = new Suspeito(
                    resultado.getInt("id_suspeito"),
                    resultado.getString("nome"),
                    resultado.getString("cpf"),
                    resultado.getDate("data_nascimento").toLocalDate()
                );

                System.out.println("ID: " + suspeito.getIdSuspeito());
                System.out.println("Nome: " + suspeito.getNome());
                System.out.println("CPF: " + suspeito.getCpf());
                System.out.println("Data de nascimento: "
                    + suspeito.getDataNascimento());
                System.out.println("--------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar suspeitos: " + e.getMessage());
        }
    }

   
    public void cadastrarSuspeito(String nome, String cpf, LocalDate nascimento) {

        String sql = "INSERT INTO sip.suspeito "
                   + "(nome, cpf, data_nascimento) VALUES (?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, nome);
            stmt.setString(2, cpf);
            stmt.setDate(3, java.sql.Date.valueOf(nascimento));

            stmt.executeUpdate();

            System.out.println("Suspeito cadastrado com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar suspeito: " + e.getMessage());
        }
    }

  
    public void atualizarSuspeito(int id, String nome, String cpf) {

        String sql = "UPDATE sip.suspeito SET nome = ?, cpf = ? "
                   + "WHERE id_suspeito = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, nome);
            stmt.setString(2, cpf);
            stmt.setInt(3, id);

            int linhas = stmt.executeUpdate();

            if (linhas > 0) {
                System.out.println("Suspeito atualizado com sucesso!");
            } else {
                System.out.println("Suspeito não encontrado.");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar suspeito: " + e.getMessage());
        }
    }
    
    public void excluirSuspeito(int id) {

        String sql = "DELETE FROM sip.suspeito WHERE id_suspeito = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int linhas = stmt.executeUpdate();

            if (linhas > 0) {
                System.out.println("Suspeito excluído com sucesso!");
            } else {
                System.out.println("Suspeito não encontrado.");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao excluir suspeito: " + e.getMessage());
            System.out.println("Verifique se ele está associado a algum caso.");
        }
    }
}
