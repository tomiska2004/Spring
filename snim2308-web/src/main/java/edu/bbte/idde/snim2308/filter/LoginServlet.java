package edu.bbte.idde.snim2308.filter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final String USERNAME = "admin";  // Hard-code-olt felhasználónév
    private static final String PASSWORD = "password";  // Hard-code-olt jelszó

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        if (USERNAME.equals(username) && PASSWORD.equals(password)) {
            req.getSession().setAttribute("user", username);
            resp.sendRedirect("events-page");
        } else {
            resp.sendRedirect("login.jsp");
        }
    }
}
