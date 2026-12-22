package com;

import java.io.IOException;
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
        // If name not provided yet, show a small form for t1
        if (request.getParameter("t1") == null) {
            response.setContentType("text/html");
            response.getWriter().println(
                "<html><body><form action='FirstServlet' method='POST'>" +
                "Name: <input type='text' name='t1'>" +
                "<input type='submit' value='Next'>" +
                "</form></body></html>"
            );
        } else {
            doPost(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // name wouldn't have any value as its read from request
        String name = request.getParameter("t1");
        String address = request.getParameter("t2");
        //Cookie[] cookies = request.getCookies();
        PrintWriter out = response.getWriter();
        out.println("<html><body>Your Name is: "+name+", ");
        /*
         * for(int i = 0; i < cookies.length; i++) {
         * out.print("Cookie value at "+i+": "+cookies[i].getValue()+"<br/>"); }
         */
        HttpSession session = request.getSession();
        out.println("<p>Name from session: "+session.getAttribute("k1")+"</p>");
        out.print("<p>Session id: "+session.getId()+"</p>");
        out.print("<p>Session is new: "+session.isNew()+"</p>");
        out.println("Address is: "+address+"</body></html>");
        session.invalidate();
    }