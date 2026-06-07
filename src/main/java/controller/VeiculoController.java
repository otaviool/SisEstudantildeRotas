package controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import dao.DAOFactory;
import dao.VeiculoDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Veiculo;

@WebServlet("/veiculos")
public class VeiculoController extends HttpServlet {
    private VeiculoDAO veiculoDAO;

    @Override
    public void init() throws ServletException {
        veiculoDAO = DAOFactory.getVeiculoDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";
        try {
            // Convertido para Rule Switch (Java 14+) - Adequado ao Java 17 do projeto
            switch (action) {
                case "new"    -> showNewForm(req, resp);
                case "insert" -> insertVeiculo(req, resp);
                case "edit"   -> showEditForm(req, resp);
                case "update" -> updateVeiculo(req, resp);
                case "delete" -> deleteVeiculo(req, resp);
                default       -> listVeiculo(req, resp);
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }

    private void listVeiculo(HttpServletRequest req, HttpServletResponse resp) throws SQLException, ServletException, IOException {
        List<Veiculo> veiculos = veiculoDAO.findAll();
        req.setAttribute("veiculos", veiculos);
        req.getRequestDispatcher("/veiculo-list.jsp").forward(req, resp);
    }

    private void showNewForm(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/veiculo-form.jsp").forward(req, resp);
    }

    private void insertVeiculo(HttpServletRequest req, HttpServletResponse resp) throws SQLException, IOException, ServletException {
        Veiculo v = parseVeiculoFromRequest(req);
        String erro = validateVeiculo(v);
        if (erro != null) {
            req.setAttribute("erro", erro);
            req.setAttribute("veiculo", v);
            req.getRequestDispatcher("/veiculo-form.jsp").forward(req, resp);
            return;
        }
        veiculoDAO.save(v);
        req.getSession().setAttribute("flash", "Veículo salvo com sucesso!");
        resp.sendRedirect(req.getContextPath() + "/veiculos?action=list");
    }

    private void showEditForm(HttpServletRequest req, HttpServletResponse resp) throws SQLException, ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        Veiculo v = veiculoDAO.findById(id);
        req.setAttribute("veiculo", v);
        req.getRequestDispatcher("/veiculo-form.jsp").forward(req, resp);
    }

    private void updateVeiculo(HttpServletRequest req, HttpServletResponse resp) throws SQLException, IOException, ServletException {
        Veiculo v = parseVeiculoFromRequest(req);
        String idStr = req.getParameter("id");
        if (idStr != null && !idStr.isEmpty()) v.setId(Integer.parseInt(idStr));
        String erro = validateVeiculo(v);
        if (erro != null) {
            req.setAttribute("erro", erro);
            req.setAttribute("veiculo", v);
            req.getRequestDispatcher("/veiculo-form.jsp").forward(req, resp);
            return;
        }
        veiculoDAO.update(v);
        req.getSession().setAttribute("flash", "Veículo atualizado com sucesso!");
        resp.sendRedirect(req.getContextPath() + "/veiculos?action=list");
    }

    private void deleteVeiculo(HttpServletRequest req, HttpServletResponse resp) throws SQLException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        veiculoDAO.delete(id);
        req.getSession().setAttribute("flash", "Veículo excluído com sucesso!");
        resp.sendRedirect(req.getContextPath() + "/veiculos?action=list");
    }

    private Veiculo parseVeiculoFromRequest(HttpServletRequest req) {
        Veiculo v = new Veiculo();
        v.setModelo(req.getParameter("modelo"));
        v.setPlaca(req.getParameter("placa"));
        return v;
    }

    private String validateVeiculo(Veiculo v) {
        if (v.getModelo() == null || v.getModelo().trim().isEmpty()) return "Modelo é obrigatório.";
        if (v.getPlaca() == null || v.getPlaca().trim().isEmpty()) return "Placa é obrigatória.";
        return null;
    }
}