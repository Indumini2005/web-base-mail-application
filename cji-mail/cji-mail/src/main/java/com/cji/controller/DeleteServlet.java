package com.cji.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.cji.services.TrashService;

@WebServlet("/DeleteServlet")
public class DeleteServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int mailId = Integer.parseInt(req.getParameter("mailId"));

        boolean success = TrashService.permanentDeleteMail(mailId);

        // Always redirect back to Trash page
        resp.sendRedirect("TrashServlet");
    }
}
