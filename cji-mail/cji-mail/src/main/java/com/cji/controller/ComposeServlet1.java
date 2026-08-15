package com.cji.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.cji.dto.MailDTO;
import com.cji.dto.UserDTO;
import com.cji.services.ComposeService;
import com.cji.util.Connect;
@WebServlet("/ComposeServlet1")
public class ComposeServlet1 extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        UserDTO sender = (UserDTO) session.getAttribute("UserDTO");
        if (sender == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        try {
            // 1. Get form data
            String recipientEmail = req.getParameter("to");
            String subject = req.getParameter("subject");
            String body = req.getParameter("body");
            String action = req.getParameter("action"); // "Send" or "Draft"

            // 2. Find recipient_id by email
            int recipientId = getUserIdByEmail(recipientEmail);
            if (recipientId == -1) {
                resp.sendRedirect("compose.jsp?error=RecipientNotFound");
                return;
            }

            // 3. Create MailDTO
            MailDTO mail = new MailDTO();
            mail.setSenderId(sender.getUserId());
            mail.setRecipientId(recipientId);
            mail.setSubject(subject);
            mail.setBody(body);
            mail.setDraft("Draft".equalsIgnoreCase(action));

            // 4. Save mail
            boolean success = ComposeService.sendMail(mail);

            if (success) {
                if (mail.isDraft()) {
                    resp.sendRedirect("draft.jsp"); // Redirect to draft page
                } else {
                    resp.sendRedirect("sent.jsp");  // Redirect to sent page
                }
            } else {
                resp.sendRedirect("compose.jsp?error=MailNotSent");
            }

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect("compose.jsp?error=Exception");
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.sendRedirect("compose.jsp");
    }

    // 🔹 Helper method to fetch user_id from email
    private int getUserIdByEmail(String email) {
        int userId = -1;
        String sql = "SELECT user_id FROM users WHERE email = ?";

        try (Connection conn = Connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                userId = rs.getInt("user_id");
            }
            rs.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return userId;
    }
}
