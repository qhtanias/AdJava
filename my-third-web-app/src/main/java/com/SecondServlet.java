package com;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/SecondServlet")
public class SecondServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession();
        String name = request.getParameter("t1");
        if (name == null) {
            name = (String) session.getAttribute("k1");
        }
        String address = request.getParameter("t2");

        out.println("<html><body>Your Name is: " + name + ", ");
        out.println("<p>Name from session: " + session.getAttribute("k1") + "</p>");
        out.print("<p>Session id: " + session.getId() + "</p>");
        out.print("<p>Session is new: " + session.isNew() + "</p>");
        out.println("Address is: " + address + "</body></html>");
    }
}