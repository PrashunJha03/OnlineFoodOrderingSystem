package com.foodOrdering;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if ("admin".equals(username) && "1234".equals(password)) {


            response.sendRedirect("order.html");

        } else {

            response.setContentType("text/html");

            response.getWriter().println(
                "<h3>Invalid Username or Password!</h3>");

            response.getWriter().println(
                "<a href='login.html'>Try Again</a>");
        }
    }
}
