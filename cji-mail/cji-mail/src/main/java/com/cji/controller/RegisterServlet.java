package com.cji.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.cji.domain.User;
import com.cji.services.RegisterService;

public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String userName = req.getParameter("username");
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        User user = new User();
        user.setUsername(userName);
        user.setEmail(email);
        user.setPassword(password);

        try {
            int result = RegisterService.createUser(user);
            if (result > 0) {
                resp.sendRedirect("login.jsp"); // redirect after successful registration
            } else {
                resp.sendRedirect("register.jsp"); // or show an error page
            }
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect("error.jsp"); // optional
        }
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.sendRedirect("register.jsp"); // redirect GET requests to the form
    }
}
