package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/login")
public class LoginController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = req.getParameter("email");
        String senha = req.getParameter("senha");

        if ("admin@estudantil.com".equalsIgnoreCase(email) && "1234".equals(senha)) {
            HttpSession session = req.getSession();
            session.setAttribute("usuarioLogado", email);
            resp.sendRedirect(req.getContextPath() + "/rotas?action=list");
        } else {
            req.setAttribute("erro", "Credenciais inválidas");
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
        }
    }
}
