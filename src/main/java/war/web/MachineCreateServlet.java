package war.web;

import war.model.*;
import war.repo.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;
import java.io.IOException;
import java.time.LocalDate;

@WebServlet({"/machines/new","/machines/create"})
public class MachineCreateServlet extends HttpServlet {
  @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    req.setAttribute("clients", new ClientRepository().findAll());
    req.getRequestDispatcher("/WEB-INF/views/machine/form.jsp").forward(req, resp);
  }

  @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    req.setCharacterEncoding("UTF-8");
    Machine m = new Machine();
    m.setNumeroSerie(req.getParameter("numeroSerie"));
    m.setMarqueModele(req.getParameter("marqueModele"));
    m.setDescription(req.getParameter("description"));
    m.setClient(new ClientRepository().findById(Long.parseLong(req.getParameter("clientId"))));
    if (!req.getParameter("dateFabrication").isEmpty())
      m.setDateFabrication(LocalDate.parse(req.getParameter("dateFabrication")));
    if (!req.getParameter("dateFinMaintenance").isEmpty())
      m.setDateFinMaintenance(LocalDate.parse(req.getParameter("dateFinMaintenance")));
    m.setNotes(req.getParameter("notes"));
    new MachineRepository().save(m);
    resp.sendRedirect(req.getContextPath()+"/machines");
  }
}
