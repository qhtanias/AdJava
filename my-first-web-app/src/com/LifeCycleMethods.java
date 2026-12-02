package com;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// 1. ADDED @WebServlet ANNOTATION so the browser can actually find it
@WebServlet("/LifeCycleMethods")
public class LifeCycleMethods extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private int a = 1;
    private int b = 1;

    public void init(ServletConfig config) throws ServletException {
        // 2. MUST call super.init(config) or the servlet will crash at runtime
        super.init(config); 
        a++;
        System.out.println("init() method is called");
    }

    /**
     * @see Servlet#destroy()
     */
    public void destroy() {
        a = 0;
        b = 0;
        // 3. FIXED TYPO in the console log ("destory" -> "destroy")
        System.out.println("destroy() method is called");
    }

    /**
     * @see HttpServlet#service(HttpServletRequest request, HttpServletResponse response)
     */
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 4. ADDED Content-Type so the browser renders the HTML properly
        response.setContentType("text/html");
        
        b++;
        System.out.println("service() method is called");
        PrintWriter printWriter = response.getWriter();
        printWriter.print("<html><body>");
        printWriter.print("<h3>a = " + a + ", b = " + b + "</h3>");
        printWriter.print("</body></html>");
    }
}