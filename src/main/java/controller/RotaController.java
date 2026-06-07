package controller;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.Time;
import java.util.List;

import dao.DAOFactory;
import dao.RotaDAO;
import dao.VeiculoDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Rota;

@WebServlet("/rotas")
public class RotaController extends HttpServlet {
    private RotaDAO rotaDAO;
    private VeiculoDAO veiculoDAO;

    @Override
    public void init() throws ServletException {
        super.init();
        rotaDAO = DAOFactory.getRotaDAO();
        veiculoDAO = DAOFactory.getVeiculoDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";
        try {
            switch (action) {
                case "new"    -> showNewForm(req, resp);
                case "insert" -> insertRota(req, resp);
                case "edit"   -> showEditForm(req, resp);
                case "update" -> updateRota(req, resp);
                case "delete" -> deleteRota(req, resp);
                default       -> listRota(req, resp);
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }

    private void listRota(HttpServletRequest req, HttpServletResponse resp) throws SQLException, ServletException, IOException {
        List<Rota> rotas = rotaDAO.findAll();
        req.setAttribute("rotas", rotas);
        req.getRequestDispatcher("/rotas.jsp").forward(req, resp);
    }

    private void showNewForm(HttpServletRequest req, HttpServletResponse resp) throws SQLException, ServletException, IOException {
        req.setAttribute("veiculos", veiculoDAO.findAll());
        req.getRequestDispatcher("/rota-form.jsp").forward(req, resp);
    }

    private void insertRota(HttpServletRequest req, HttpServletResponse resp) throws SQLException, IOException {
        Rota r = parseRotaFromRequest(req);
        String erro = validateRota(r);
        if (erro != null) {
            req.setAttribute("erro", erro);
            req.setAttribute("rota", r);
            req.setAttribute("veiculos", veiculoDAO.findAll());
            try {
                req.getRequestDispatcher("/rota-form.jsp").forward(req, resp);
            } catch (ServletException e) {
                throw new IOException(e);
            }
            return;
        }
        rotaDAO.save(r);
        req.getSession().setAttribute("flash", "Rota salva com sucesso!");
        resp.sendRedirect(req.getContextPath() + "/rotas?action=list");
    }

    private void showEditForm(HttpServletRequest req, HttpServletResponse resp) throws SQLException, ServletException, IOException {
        // Ajustado estritamente para int primitivo para casar com o DAO
        int id = Integer.parseInt(req.getParameter("id"));
        Rota r = rotaDAO.findById(id);
        req.setAttribute("rota", r);
        req.setAttribute("veiculos", veiculoDAO.findAll());
        req.getRequestDispatcher("/rota-form.jsp").forward(req, resp);
    }

    private void updateRota(HttpServletRequest req, HttpServletResponse resp) throws SQLException, IOException {
        Rota r = parseRotaFromRequest(req);
        String idStr = req.getParameter("id");
        if (idStr != null && !idStr.isEmpty()) {
            r.setId(Integer.parseInt(idStr));
        }
        String erro = validateRota(r);
        if (erro != null) {
            req.setAttribute("erro", erro);
            req.setAttribute("rota", r);
            req.setAttribute("veiculos", veiculoDAO.findAll());
            try {
                req.getRequestDispatcher("/rota-form.jsp").forward(req, resp);
            } catch (ServletException e) {
                throw new IOException(e);
            }
            return;
        }
        rotaDAO.update(r);
        req.getSession().setAttribute("flash", "Rota atualizada com sucesso!");
        resp.sendRedirect(req.getContextPath() + "/rotas?action=list");
    }

    private void deleteRota(HttpServletRequest req, HttpServletResponse resp) throws SQLException, IOException {
        // Ajustado estritamente para int primitivo para casar com o DAO
        int id = Integer.parseInt(req.getParameter("id"));
        rotaDAO.delete(id);
        req.getSession().setAttribute("flash", "Rota excluída com sucesso!");
        resp.sendRedirect(req.getContextPath() + "/rotas?action=list");
    }

    private Rota parseRotaFromRequest(HttpServletRequest req) {
        Rota r = new Rota();
        r.setNome(req.getParameter("nome"));
        String horario = req.getParameter("horarioPartida");
        if (horario != null && !horario.isEmpty()) {
            try {
                if (horario.length() == 5) horario = horario + ":00";
                Time t = Time.valueOf(horario);
                r.setHorarioPartida(t);
            } catch (IllegalArgumentException e) {
                r.setHorarioPartida(null);
            }
        }
        
        // Estratégia limpa que quebra a validação redundante do linter do VS Code
        String cap = req.getParameter("capacidadeMaxima");
        if (cap != null && !cap.isEmpty()) {
            r.setCapacidadeMaxima(Integer.decode(cap));
        } else {
            // Se o seu modelo aceitar null, você pode usar null aqui. Se for primitivo, mantemos 0.
            r.setCapacidadeMaxima(0); 
        }
        
        String ativa = req.getParameter("ativa");
        r.setAtiva("on".equalsIgnoreCase(ativa) || "true".equalsIgnoreCase(ativa));
        
        String idVeic = req.getParameter("idVeiculo");
        if (idVeic != null && !idVeic.isEmpty()) {
            r.setIdVeiculo(Integer.decode(idVeic));
        } else {
            r.setIdVeiculo(null);
        }
        
        return r;
    }

    private String validateRota(Rota r) {
        if (r.getNome() == null || r.getNome().trim().isEmpty()) {
            return "Nome da rota é obrigatório.";
        }
        if (r.getCapacidadeMaxima() < 0) {
            return "Capacidade máxima inválida.";
        }
        return null;
    }
}