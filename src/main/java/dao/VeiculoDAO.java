package dao;

import model.Veiculo;

import java.sql.SQLException;
import java.util.List;

public interface VeiculoDAO {
    Veiculo findById(int id) throws SQLException;
    List<Veiculo> findAll() throws SQLException;
    void save(Veiculo veiculo) throws SQLException;
    void update(Veiculo veiculo) throws SQLException;
    void delete(int id) throws SQLException;
}
