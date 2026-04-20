package war.web;

import war.model.Machine;
import war.repo.MachineRepository;
import war.repo.ClientRepository;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;
import java.io.IOException;
import java.time.LocalDate;

@WebServlet({"/machines/edit","/machines/update"})
public class MachineEditServlet extends HttpServlet {
  @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    long id = Long.parseLong(req.getParameter("id"));
    req.setAttribute("machine", new MachineRepository().findById(id));
    req.setAttribute("clients", new ClientRepository().findAll());
    req.getRequestDispatcher("/WEB-INF/views/machine/form-edit.jsp").forward(req, resp);
  }

  @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    req.setCharacterEncoding("UTF-8");
    long id = Long.parseLong(req.getParameter("id"));
    MachineRepository mRepo = new MachineRepository();
    Machine m = mRepo.findById(id);

    m.setNumeroSerie(req.getParameter("numeroSerie"));
    m.setMarqueModele(req.getParameter("marqueModele"));
    m.setDescription(req.getParameter("description"));
    m.setClient(new ClientRepository().findById(Long.parseLong(req.getParameter("clientId"))));
    String df = req.getParameter("dateFabrication");
    m.setDateFabrication((df==null||df.isEmpty())?null:LocalDate.parse(df));
    String fm = req.getParameter("dateFinMaintenance");
    m.setDateFinMaintenance((fm==null||fm.isEmpty())?null:LocalDate.parse(fm));
    m.setNotes(req.getParameter("notes"));

    mRepo.save(m);
    resp.sendRedirect(req.getContextPath()+"/machines");
  }
}
