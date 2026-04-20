package war.web;

import war.repo.MachineRepository;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;

import java.io.IOException;

@WebServlet("/machines")
public class MachineListServlet extends HttpServlet {
  @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    req.setAttribute("machines", new MachineRepository().findAll());
    req.getRequestDispatcher("/WEB-INF/views/machine/list.jsp").forward(req, resp);
  }
}
