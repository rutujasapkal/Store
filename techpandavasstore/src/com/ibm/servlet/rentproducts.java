package com.ibm.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Blob;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Base64;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ibm.dbconnect.RentalDBConnect;

/**
 * Servlet implementation class rentproducts
 */
@WebServlet("/rentproducts")
public class rentproducts extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public rentproducts() {
		super();
		// TODO Auto-generated constructor stub
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try(PrintWriter out = response.getWriter()) {
			
			int quantity = Integer.parseInt(request.getParameter("quan"));
			int duration = Integer.parseInt(request.getParameter("days"));
			int pid = Integer.parseInt(request.getParameter("product_id"));
			double price = Double.parseDouble(request.getParameter("price"));
			String productname = request.getParameter("product_name");
			
			double totalprice = price * quantity * duration;
			
			
			
			request.setAttribute("totalprice", totalprice);
			request.setAttribute("pid", pid);
			request.setAttribute("pname", productname);
			request.setAttribute("days", duration);
			request.setAttribute("quantity", quantity);
			request.getRequestDispatcher("confirm.jsp").forward(request, response);
			
			/*out.println("<html>"); 
		    out.println("<head>");

		    out.println("<title>Order Success</title>");*/
			//out.println("Total price = "+totalprice);
			//out.println("<button onclick='cancelOrder()'>Cancel Order</button>");
			

					
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
