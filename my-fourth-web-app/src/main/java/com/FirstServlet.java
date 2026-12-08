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
        // 1. Set content type (Good practice)
        response.setContentType("text/html");

        // 2. Retrieve the parameter
        String name = request.getParameter("t1");
        
        // 3. Get the PrintWriter
        PrintWriter out = response.getWriter();
        
        // 4. Print the HTML. (Note: Because you are including another file below, 
        // you might want to keep this HTML open, or close it here depending on what second.html contains)
        out.println("<html><body>");
        out.println("<p>Your Name is: " + name + "</p>");
        
        // 5. Include the second.html file
//        RequestDispatcher rd = request.getRequestDispatcher("second.html");
//        rd.include(request, response);
        
        // 6. Close the HTML tags AFTER the include
        out.println("</body></html>");
    }
}