//package war.web;
//
//import war.model.Client;
//import war.repo.ClientRepository;
//import jakarta.servlet.*;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.*;
//import java.io.IOException;
//
//@WebServlet({"/clients/new","/clients/create"})
//public class ClientCreateServlet extends HttpServlet {
//    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        req.getRequestDispatcher("/WEB-INF/views/client/form.jsp").forward(req, resp);
//    }
//    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        req.setCharacterEncoding("UTF-8");
//        Client c = new Client();
//        c.setNumeroClient(req.getParameter("numeroClient"));
//        c.setNomEntreprise(req.getParameter("nomEntreprise"));
//        c.setAdresse(req.getParameter("adresse"));
//        c.setEmail(req.getParameter("email"));
//        c.setTelephone(req.getParameter("telephone"));
//        c.setNotes(req.getParameter("notes"));
//        ClientRepository.get().save(c);
//        resp.sendRedirect(req.getContextPath()+"/clients");
//    }
//}


package war.web;

import war.model.Client;
import war.repo.ClientRepository;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet({"/clients/new","/clients/create"})
public class ClientCreateServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/client/form.jsp").forward(req, resp);
    }
    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        Client c = new Client();
        c.setNumeroClient(req.getParameter("numeroClient"));
        c.setNomEntreprise(req.getParameter("nomEntreprise"));
        c.setAdresse(req.getParameter("adresse"));
        c.setEmail(req.getParameter("email"));
        c.setTelephone(req.getParameter("telephone"));
        c.setNotes(req.getParameter("notes"));
        
        ClientRepository repo = new ClientRepository();
        repo.save(c);
        
        resp.sendRedirect(req.getContextPath()+"/clients");
    }
}
