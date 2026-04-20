package war.web;

import war.model.Client;
import war.repo.ClientRepository;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;

import java.io.IOException;

@WebServlet({"/clients/edit","/clients/update"})
public class ClientEditServlet extends HttpServlet {
  @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    long id = Long.parseLong(req.getParameter("id"));
    Client c = new ClientRepository().findById(id);
    req.setAttribute("client", c);
    req.getRequestDispatcher("/WEB-INF/views/client/form.jsp").forward(req, resp);
  }

  @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    req.setCharacterEncoding("UTF-8");
    long id = Long.parseLong(req.getParameter("id"));
    ClientRepository repo = new ClientRepository();
    Client c = repo.findById(id);
    c.setNumeroClient(req.getParameter("numeroClient"));
    c.setNomEntreprise(req.getParameter("nomEntreprise"));
    c.setAdresse(req.getParameter("adresse"));
    c.setEmail(req.getParameter("email"));
    c.setTelephone(req.getParameter("telephone"));
    c.setNotes(req.getParameter("notes"));
    repo.save(c);
    resp.sendRedirect(req.getContextPath()+"/clients");
  }
}
