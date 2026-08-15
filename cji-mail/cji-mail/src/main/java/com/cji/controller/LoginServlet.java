package com.cji.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.cji.dto.UserDTO;
import com.cji.services.LoginService;

public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        try {
            UserDTO userDTO = LoginService.authenticateUserAndReturnDTO(username, password);
            System.out.println("Returned user = " + userDTO);

            if (userDTO != null) {
                HttpSession session = req.getSession();
                session.setAttribute("UserDTO", userDTO); 
                
                // Redirect to inbox servlet
                resp.sendRedirect("inbox");
            } else {
                resp.sendRedirect("login.jsp?error=InvalidCredentials");
            }
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect("login.jsp?error=Exception");
        }
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        resp.sendRedirect("login.jsp");
    }
}
