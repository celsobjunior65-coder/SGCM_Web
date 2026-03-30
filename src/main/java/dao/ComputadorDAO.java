package dao;

import modelo.Computador;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ComputadorDAO {

    // CREATE
    public void inserir(Computador c) {
        String sql = "INSERT INTO computador "
                   + "(patrimonio, marca, modelo, setor, status) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement st = conn.prepareStatement(sql)) {

            st.setString(1, c.getPatrimonio());
            st.setString(2, c.getMarca());
            st.setString(3, c.getModelo());
            st.setString(4, c.getSetor());
            st.setString(5, c.getStatus());

            st.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir computador: " + e.getMessage(), e);
        }
    }

    // READ
    public List<Computador> listarTodos() {
        List<Computador> lista = new ArrayList<>();
        String sql = "SELECT id_computador, patrimonio, marca, modelo, setor, status "
                   + "FROM computador";

        try (Connection conn = Conexao.conectar();
             PreparedStatement st = conn.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {

            while (rs.next()) {
                Computador c = new Computador();
                c.setIdComputador(rs.getInt("id_computador"));
                c.setPatrimonio(rs.getString("patrimonio"));
                c.setMarca(rs.getString("marca"));
                c.setModelo(rs.getString("modelo"));
                c.setSetor(rs.getString("setor"));
                c.setStatus(rs.getString("status"));

                lista.add(c);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar computadores: " + e.getMessage(), e);
        }

        return lista;
    }

    // UPDATE
    public void atualizar(Computador c) {
        String sql = "UPDATE computador "
                   + "SET patrimonio=?, marca=?, modelo=?, setor=?, status=? "
                   + "WHERE id_computador=?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement st = conn.prepareStatement(sql)) {

            st.setString(1, c.getPatrimonio());
            st.setString(2, c.getMarca());
            st.setString(3, c.getModelo());
            st.setString(4, c.getSetor());
            st.setString(5, c.getStatus());
            st.setInt(6, c.getIdComputador());

            st.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar computador: " + e.getMessage(), e);
        }
    }

    // DELETE
    public void excluir(int idComputador) {
        String sql = "DELETE FROM computador WHERE id_computador=?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement st = conn.prepareStatement(sql)) {

            st.setInt(1, idComputador);
            st.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao excluir computador: " + e.getMessage(), e);
        }
    }

   
}
