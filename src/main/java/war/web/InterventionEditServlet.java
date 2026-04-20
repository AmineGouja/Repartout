package war.web;

import war.model.*;
import war.repo.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;
import java.io.IOException;
import java.time.LocalDate;

@WebServlet({"/interventions/edit","/interventions/update"})
public class InterventionEditServlet extends HttpServlet {
  @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    long id = Long.parseLong(req.getParameter("id"));
    req.setAttribute("intervention", new InterventionRepository().findById(id));
    req.setAttribute("machines", new MachineRepository().findAll());
    req.setAttribute("etats", EtatIntervention.values());
    req.getRequestDispatcher("/WEB-INF/views/intervention/form.jsp").forward(req, resp);
  }

  @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    req.setCharacterEncoding("UTF-8");
    InterventionRepository repo = new InterventionRepository();
    long id = Long.parseLong(req.getParameter("id"));
    Intervention i = repo.findById(id);

    long machineId = Long.parseLong(req.getParameter("machineId"));
    i.setMachine(new MachineRepository().findById(machineId));
    i.setDescriptionProbleme(req.getParameter("descriptionProbleme"));
    String dip = req.getParameter("dateInterventionPrevisionnelle");
    i.setDateInterventionPrevisionnelle((dip==null || dip.isEmpty()) ? null : LocalDate.parse(dip));
    i.setNomTechnicien(req.getParameter("nomTechnicien"));
    i.setEtat(EtatIntervention.valueOf(req.getParameter("etat")));
    i.setNotes(req.getParameter("notes"));

    repo.save(i);
    resp.sendRedirect(req.getContextPath()+"/interventions");
  }
}
