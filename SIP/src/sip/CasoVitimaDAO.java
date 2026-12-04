
package sip;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CasoVitimaDAO {

    public void cadastrarVitimaPorCaso(int idCaso, int idVitima,
                                       String tipoDano) {

        String sql = "INSERT INTO sip.caso_vitima "
                   + "(id_caso, id_vitima, tipo_dano) "
                   + "VALUES (?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, idCaso);
            stmt.setInt(2, idVitima);
            stmt.setString(3, tipoDano);

            stmt.executeUpdate();

            System.out.println("Vítima associada ao caso com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar associação: " + e.getMessage());
        }
    }

    public void listarVitimasPorCaso() {

        String sql = "SELECT cv.id_caso, c.titulo AS caso, "
                   + "cv.id_vitima, v.nome AS vitima, "
                   + "cv.tipo_dano "
                   + "FROM sip.caso_vitima cv "
                   + "INNER JOIN sip.caso c "
                   + "ON cv.id_caso = c.id_caso "
                   + "INNER JOIN sip.vitima v "
                   + "ON cv.id_vitima = v.id_vitima "
                   + "ORDER BY cv.id_caso, cv.id_vitima";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            System.out.println("\n=== VITIMAS POR CASO ===");

            while (resultado.next()) {

                CasoVitima casoVitima = new CasoVitima(
                    resultado.getInt("id_caso"),
                    resultado.getInt("id_vitima"),
                    resultado.getString("tipo_dano")
                );

                System.out.println("ID do caso: "
                    + resultado.getInt("id_caso"));

                System.out.println("Caso: "
                    + resultado.getString("caso"));

                System.out.println("ID da vítima: "
                    + resultado.getInt("id_vitima"));

                System.out.println("Vítima: "
                    + resultado.getString("vitima"));

                System.out.println("Tipo de dano: "
                    + casoVitima.getTipoDano());

                System.out.println("--------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar vítimas por caso: "
                + e.getMessage());
        }
    }

    public void atualizarTipoDano(int idCaso, int idVitima,
                                  String novoTipoDano) {

        String sql = "UPDATE sip.caso_vitima "
                   + "SET tipo_dano = ? "
                   + "WHERE id_caso = ? AND id_vitima = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, novoTipoDano);
            stmt.setInt(2, idCaso);
            stmt.setInt(3, idVitima);

            int linhas = stmt.executeUpdate();

            if (linhas > 0) {
                System.out.println("Tipo de dano atualizado com sucesso!");
            } else {
                System.out.println("Associação não encontrada.");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar tipo de dano: "
                + e.getMessage());
        }
    }
}
