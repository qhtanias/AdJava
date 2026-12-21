package com;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/FirstServlet")
public class FirstServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Show a simple form to enter the name (t1)
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<form action='FirstServlet' method='POST'>");
        out.println("Name: <input type='text' name='t1'>");
        out.println("<input type='submit' value='Go'>");
        out.println("</form></body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("text/html");
        
        String name = request.getParameter("t1");
        HttpSession session = request.getSession();
        session.setAttribute("k1", name);
        
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("Your Name is: " + name);
        out.print("<p>Session id: " + session.getId() + "</p>");
        out.println("<p>Session is new: " + session.isNew() + "</p>");
        out.println("<form action='SecondServlet' method='POST'>");
        out.println("Address: <input type='text' name='t2'>");
        out.println("<input type='submit' value='submit'>");
        out.println("</form></body></html>");
    }
}