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
		// 1. Get parameters from the request
		String name = request.getParameter("t1");
		
		// Note: You are referencing 'address' but never retrieving it from the request.
		// You likely need to uncomment the line below if you have a parameter named "t2".
		// String address = request.getParameter("t2"); 
		String address = "N/A"; // Placeholder so the code compiles

		// 2. Set the content type (Good practice, though not strictly required if just printing raw text)
		response.setContentType("text/html");

		PrintWriter out = response.getWriter();
		
		// 3. Fix the HTML structure. 
		// You cannot open and close <body></body> multiple times like you had originally.
		out.println("<html><body>");
		out.println("<p>Your Name is: " + name + "</p>");
		
		// Fixed the broken "<><>" HTML tag and removed the trailing comma for cleaner output
		out.println("<p>Your Name is: " + name + "</p>"); 
		out.println("<p>Address is: " + address + "</p>");
		out.println("</body></html>");

		// 4. Include the second.html file.
		// WARNING: Including a full HTML file here will result in nested <html> and <body> tags.
		// If second.html is a fragment (just a div or text), this is fine.
		// If it is a full page, consider using rd.forward() instead of rd.include(), 
		// or remove the HTML tags you printed above.
		RequestDispatcher rd = request.getRequestDispatcher("second.html");
		rd.include(request, response);
	}
}