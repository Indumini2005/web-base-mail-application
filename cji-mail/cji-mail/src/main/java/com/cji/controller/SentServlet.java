package com.cji.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.cji.dto.MailDTO;
import com.cji.dto.UserDTO;
import com.cji.services.InboxService;
import com.cji.services.SentService;
@WebServlet("/SentServlet")
public class SentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("UserDTO") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        UserDTO user = (UserDTO) session.getAttribute("UserDTO");
        if (user == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        List<MailDTO> sentMails = SentService.getSentMails(user.getUserId());
        req.setAttribute("user", user);
        req.setAttribute("sentMails", sentMails);
        req.getRequestDispatcher("sent.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("UserDTO") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        UserDTO user = (UserDTO) session.getAttribute("UserDTO");
        int mailId = Integer.parseInt(req.getParameter("mailId"));
        String role = req.getParameter("role"); 
        boolean success = false;

        if ("sender".equals(role)) {
            // Mark deleted by sender
            success = SentService.softDeleteBySender(mailId, user.getUserId());
        } 
        resp.sendRedirect("SentServlet");
    }
}
