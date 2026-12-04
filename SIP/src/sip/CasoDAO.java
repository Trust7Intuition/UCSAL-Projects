package sip;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class CasoDAO {

    public void listarCasos() {

        String sql = "SELECT id_caso, titulo, data_abertura, status "
                   + "FROM sip.caso ORDER BY id_caso";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            System.out.println("\n=== CASOS CADASTRADOS ===");

            while (resultado.next()) {

                Caso caso = new Caso(
                    resultado.getInt("id_caso"),
                    resultado.getString("titulo"),
                    resultado.getDate("data_abertura").toLocalDate(),
                    resultado.getString("status")
                );

                System.out.println("ID: " + caso.getIdCaso());
                System.out.println("Título: " + caso.getTitulo());
                System.out.println("Data de abertura: " + caso.getDataAbertura());
                System.out.println("Status: " + caso.getStatus());
                System.out.println("--------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar casos: " + e.getMessage());
        }
    }

    public void cadastrarCaso(String titulo, LocalDate data, String status) {

        String sql = "INSERT INTO sip.caso (titulo, data_abertura, status) "
                   + "VALUES (?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, titulo);
            stmt.setDate(2, java.sql.Date.valueOf(data));
            stmt.setString(3, status);

            stmt.executeUpdate();

            System.out.println("Caso cadastrado com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar caso: " + e.getMessage());
        }
    }

    public void atualizarCaso(int id, String titulo, String status) {

        String sql = "UPDATE sip.caso SET titulo = ?, status = ? "
                   + "WHERE id_caso = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, titulo);
            stmt.setString(2, status);
            stmt.setInt(3, id);

            int linhas = stmt.executeUpdate();

            if (linhas > 0) {
                System.out.println("Caso atualizado com sucesso!");
            } else {
                System.out.println("Caso não encontrado.");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar caso: " + e.getMessage());
        }
    }

    public void excluirCaso(int id) {

        String sql = "DELETE FROM sip.caso WHERE id_caso = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int linhas = stmt.executeUpdate();

            if (linhas > 0) {
                System.out.println("Caso excluído com sucesso!");
            } else {
                System.out.println("Caso não encontrado.");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao excluir caso: " + e.getMessage());
            System.out.println("Verifique se existem registros relacionados a esse caso.");
        }
    }
}
