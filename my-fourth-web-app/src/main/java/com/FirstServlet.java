package com;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class FirstServlet
 */
@WebServlet("/FirstServlet")
public class FirstServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public FirstServlet() {
        super();
    }

    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.getWriter().append("Served at: ").append(request.getContextPath());
    }

    /**
     * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html"); // Good practice to set content type
        String name = request.getParameter("t1");
        PrintWriter out = response.getWriter();
        
        out.println("<html><body>Your Name is: " + name + "<br>");
        
        RequestDispatcher rd = request.getRequestDispatcher("second.html");
        rd.include(request, response);
        
        // hidden form field
        out.println("<form action='SecondServlet' method='POST'>");
        out.println("Address: <input type='text' name='t2'>");
        
        // --- FIXED LINE BELOW ---
        out.println("<input type='hidden' name='t1' value='" + name + "'>");
        
        out.println("<input type='submit' value='submit'>");
        out.println("</form></body></html>");
    }
    }

    }
}