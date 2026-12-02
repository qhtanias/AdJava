package com;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class SecondServlet
 */
@WebServlet("/SecondServlet")
public class SecondServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public SecondServlet() {
        super();
    }

    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        response.getWriter().append("Served at: ").append(request.getContextPath());
    }

    /**
     * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        
        String name = request.getParameter("t1");
        String ageParam = request.getParameter("t2");
        
        int age = 0;
        try {
            age = Integer.parseInt(ageParam);
        } catch (NumberFormatException e) {
            System.out.println("Invalid or missing age parameter: " + ageParam);
        }

        // --- USING SERVLET CONTEXT ---
        ServletContext context = getServletContext();
        
        // 1. Store the data globally so other servlets/pages can use it
        context.setAttribute("globalUserName", name);
        context.setAttribute("globalUserAge", age);
        
        // 2. Read a global setting (if you configured one in web.xml)
        String appName = context.getInitParameter("appName");
        if (appName == null) {
            appName = "Default Application"; // Fallback if not found
        }

        PrintWriter printWriter = response.getWriter();
        printWriter.print("<html><body>");
        printWriter.print("<h3>Name: " + name + ", Age: " + age + "</h3>");
        printWriter.print("<p>Data has been saved to ServletContext.</p>");
        printWriter.print("<p>Application Name: " + appName + "</p>");
        printWriter.print("</body></html>");
    }
}