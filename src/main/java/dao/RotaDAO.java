package dao;

import model.Rota;

import java.sql.SQLException;
import java.util.List;

public interface RotaDAO {
    void save(Rota rota) throws SQLException;
    void update(Rota rota) throws SQLException;
    void delete(int id) throws SQLException;
    Rota findById(int id) throws SQLException;
    List<Rota> findAll() throws SQLException;
}
