package dao;

import model.Rota;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JDBCRotaDAO implements RotaDAO {

    @Override
    public void save(Rota rota) throws SQLException {
        String sql = "INSERT INTO rota (nome, horario_partida, capacidade_maxima, ativa, id_veiculo) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DAOFactory.getConnection(); PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, rota.getNome());
            ps.setTime(2, rota.getHorarioPartida());
            ps.setInt(3, rota.getCapacidadeMaxima());
            ps.setBoolean(4, rota.isAtiva());
            if (rota.getIdVeiculo() != null) ps.setInt(5, rota.getIdVeiculo()); else ps.setNull(5, Types.INTEGER);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    rota.setId(keys.getInt(1));
                }
            }
        }
    }

    @Override
    public void update(Rota rota) throws SQLException {
        String sql = "UPDATE rota SET nome=?, horario_partida=?, capacidade_maxima=?, ativa=?, id_veiculo=? WHERE id=?";
        try (Connection conn = DAOFactory.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, rota.getNome());
            ps.setTime(2, rota.getHorarioPartida());
            ps.setInt(3, rota.getCapacidadeMaxima());
            ps.setBoolean(4, rota.isAtiva());
            if (rota.getIdVeiculo() != null) ps.setInt(5, rota.getIdVeiculo()); else ps.setNull(5, Types.INTEGER);
            ps.setInt(6, rota.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM rota WHERE id=?";
        try (Connection conn = DAOFactory.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    @Override
    public Rota findById(int id) throws SQLException {
        String sql = "SELECT r.*, v.modelo AS nome_veiculo FROM rota r LEFT JOIN veiculo v ON r.id_veiculo = v.id WHERE r.id = ?";
        try (Connection conn = DAOFactory.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null;
    }

    @Override
    public List<Rota> findAll() throws SQLException {
        String sql = "SELECT r.*, v.modelo AS nome_veiculo FROM rota r LEFT JOIN veiculo v ON r.id_veiculo = v.id";
        List<Rota> list = new ArrayList<>();
        try (Connection conn = DAOFactory.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    private Rota mapRow(ResultSet rs) throws SQLException {
        Rota r = new Rota();
        r.setId(rs.getInt("id"));
        r.setNome(rs.getString("nome"));
        r.setHorarioPartida(rs.getTime("horario_partida"));
        r.setCapacidadeMaxima(rs.getInt("capacidade_maxima"));
        r.setAtiva(rs.getBoolean("ativa"));
        int idVeic = rs.getInt("id_veiculo");
        if (rs.wasNull()) r.setIdVeiculo(null); else r.setIdVeiculo(idVeic);
        r.setNomeVeiculo(rs.getString("nome_veiculo"));
        return r;
    }
}
