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
 * Servlet implementation class SecondServlet
 */
@WebServlet("/SecondServlet")
public class SecondServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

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
		protected void doPost(HttpServletRequest request, HttpServletResponse response)
	    // name wouldn't have any value as its read from request
	    String name = request.getParameter("t1");
	    String address = request.getParameter("t2");
	    Cookie[] cookies = request.getCookies();
	    PrintWriter out = response.getWriter();
	    out.println("<html><body>Your Name is: "+name+", ");
	    for(int i = 0; i < cookies.length; i++) {
	        out.print("Cookie value at "+i+": "+cookies[i].getValue());
	    }
	    out.println("Address is: "+address+"</body></html>");
	}
	}
}