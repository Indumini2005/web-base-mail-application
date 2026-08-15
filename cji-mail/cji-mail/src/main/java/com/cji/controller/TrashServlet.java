package com.cji.controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.cji.dto.MailDTO;
import com.cji.dto.UserDTO;
import com.cji.services.TrashService;

@WebServlet("/TrashServlet")
public class TrashServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Display Trash page
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("UserDTO") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        UserDTO user = (UserDTO) session.getAttribute("UserDTO");
        List<MailDTO> trashMails = TrashService.getTrashMails(user.getUserId());
        req.setAttribute("user", user);
        req.setAttribute("trashMails", trashMails);
        req.getRequestDispatcher("trash.jsp").forward(req, resp);
    }

    // Handle Soft Delete (move to trash)
  


}
