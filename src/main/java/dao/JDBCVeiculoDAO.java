package dao;

import model.Veiculo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JDBCVeiculoDAO implements VeiculoDAO {

    @Override
    public Veiculo findById(int id) throws SQLException {
        String sql = "SELECT * FROM veiculo WHERE id = ?";
        try (Connection conn = DAOFactory.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Veiculo v = new Veiculo();
                    v.setId(rs.getInt("id"));
                    v.setModelo(rs.getString("modelo"));
                    v.setPlaca(rs.getString("placa"));
                    return v;
                }
            }
        }
        return null;
    }

    @Override
    public List<Veiculo> findAll() throws SQLException {
        String sql = "SELECT * FROM veiculo";
        List<Veiculo> list = new ArrayList<>();
        try (Connection conn = DAOFactory.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Veiculo v = new Veiculo();
                v.setId(rs.getInt("id"));
                v.setModelo(rs.getString("modelo"));
                v.setPlaca(rs.getString("placa"));
                list.add(v);
            }
        }
        return list;
    }

    @Override
    public void save(Veiculo veiculo) throws SQLException {
        String sql = "INSERT INTO veiculo (modelo, placa) VALUES (?, ?)";
        try (Connection conn = DAOFactory.getConnection(); PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, veiculo.getModelo());
            ps.setString(2, veiculo.getPlaca());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    veiculo.setId(keys.getInt(1));
                }
            }
        }
    }

    @Override
    public void update(Veiculo veiculo) throws SQLException {
        String sql = "UPDATE veiculo SET modelo = ?, placa = ? WHERE id = ?";
        try (Connection conn = DAOFactory.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, veiculo.getModelo());
            ps.setString(2, veiculo.getPlaca());
            ps.setInt(3, veiculo.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM veiculo WHERE id = ?";
        try (Connection conn = DAOFactory.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
