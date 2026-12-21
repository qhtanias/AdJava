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
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String name = request.getParameter("t1");
        HttpSession session = request.getSession();
        session.setAttribute("k1", name);

        // Forward to SecondServlet (do NOT write to response before forwarding)
        RequestDispatcher rd = request.getRequestDispatcher("/SecondServlet");
        rd.forward(request, response);
    }
}