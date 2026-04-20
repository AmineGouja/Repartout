package war.web;

import war.repo.MachineRepository;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;
import java.io.IOException;

@WebServlet("/machines/delete")
public class MachineDeleteServlet extends HttpServlet {
  @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    long id = Long.parseLong(req.getParameter("id"));
    new MachineRepository().delete(id);
    resp.sendRedirect(req.getContextPath()+"/machines");
  }
}
