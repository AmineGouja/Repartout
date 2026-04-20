package war.web;

import war.repo.InterventionRepository;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;
import java.io.IOException;

@WebServlet("/interventions/delete")
public class InterventionDeleteServlet extends HttpServlet {
  @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    long id = Long.parseLong(req.getParameter("id"));
    new InterventionRepository().delete(id);
    resp.sendRedirect(req.getContextPath()+"/interventions");
  }
}
