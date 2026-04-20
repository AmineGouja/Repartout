package war.web;

import war.repo.ClientRepository;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;

import java.io.IOException;

@WebServlet("/clients/delete")
public class ClientDeleteServlet extends HttpServlet {
  @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    long id = Long.parseLong(req.getParameter("id"));
    new ClientRepository().delete(id);
    resp.sendRedirect(req.getContextPath()+"/clients");
  }
}
