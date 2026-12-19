package com;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/FirstServlet")
public class FirstServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("t1");
        String address = request.getParameter("t2");

        // create cookies
        Cookie c1 = new Cookie("name", name);
        Cookie c2 = new Cookie("address", address);
        response.addCookie(c1);
        response.addCookie(c2);

        // forward to SecondServlet
        RequestDispatcher rd = request.getRequestDispatcher("SecondServlet");
        rd.forward(request, response);
    }
}