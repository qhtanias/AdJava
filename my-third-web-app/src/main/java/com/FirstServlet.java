package com;

import java.io.IOException;
import java.io.PrintWriter; // <--- ADD THIS LINE
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/FirstServlet")
public class FirstServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        System.out.println("First Servlet starts");

        // If you are forwarding, you technically don't need PrintWriter here.
        // But if you are printing something before the forward, you need the import.
        PrintWriter out = response.getWriter(); 
        out.println("<html><body><h3>First Servlet Starts</h3></body></html>");
        
        // Forward to SecondServlet
        RequestDispatcher rd = request.getRequestDispatcher("SecondServlet");
        rd.forward(request, response);

        System.out.println("First Servlet ends");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}