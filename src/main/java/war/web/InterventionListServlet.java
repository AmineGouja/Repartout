package war.web;

import war.repo.InterventionRepository;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;
import java.io.IOException;

@WebServlet("/interventions")
public class InterventionListServlet extends HttpServlet {
  @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    req.setAttribute("interventions", new InterventionRepository().findAll());
    req.getRequestDispatcher("/WEB-INF/views/intervention/list.jsp").forward(req, resp);
  }
}
