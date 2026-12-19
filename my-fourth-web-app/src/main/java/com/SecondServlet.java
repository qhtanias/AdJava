package com;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/SecondServlet")
public class SecondServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.getWriter().append("Served at: ").append(request.getContextPath());
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Read parameters from request
        String name = request.getParameter("t1");
        String address = request.getParameter("t2");

        Cookie[] cookies = request.getCookies();

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("Your Name is: " + name + ", ");

        if (cookies != null) {
            for (int i = 0; i < cookies.length; i++) {
                out.print("Cookie name: " + cookies[i].getName()
                        + " = " + cookies[i].getValue() + "<br>");
            }
        } else {
            out.println("No cookies found.<br>");
        }

        out.println("Address is: " + address);
        out.println("</body></html>");
    }
}