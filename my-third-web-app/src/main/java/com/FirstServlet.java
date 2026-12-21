package com;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.RequestDispatcher;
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
        
        System.out.println("First Servlet starts");

        PrintWriter out = response.getWriter();
        out.println("<html><body><h3>First Servlet Starts</h3></body></html>");

        // Session handling (was misplaced outside doGet — now inside doGet)
        HttpSession session = request.getSession();
        session.setAttribute("k1", "name");

        // Forward to SecondServlet
        RequestDispatcher rd = request.getRequestDispatcher("/SecondServlet");
        rd.forward(request, response);
        
        System.out.println("First Servlet ends");
        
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
        out.println("<p>Session id: " + session.getId() + "</p>");
        out.println("<form action='SecondServlet' method='POST'>");
        out.println("Address: <input type='text' name='t2'>");
        out.println("<input type='submit' value='submit'>");
        out.println("</form></body></html>");
        
    }}
    
    