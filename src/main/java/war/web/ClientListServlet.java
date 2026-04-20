//package war.web;
//
//import war.repo.ClientRepository;
//import jakarta.servlet.*;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.*;
//import java.io.IOException;
//
//@WebServlet("/clients")
//public class ClientListServlet extends HttpServlet {
//    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        req.setAttribute("clients", ClientRepository.get().findAll());
//        req.getRequestDispatcher("/WEB-INF/views/client/list.jsp").forward(req, resp);
//    }
//}


package war.web;

import war.repo.ClientRepository;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/clients")
public class ClientListServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        ClientRepository repo = new ClientRepository();
        req.setAttribute("clients", repo.findAll());
        req.getRequestDispatcher("/WEB-INF/views/client/list.jsp").forward(req, resp);
    }
}

