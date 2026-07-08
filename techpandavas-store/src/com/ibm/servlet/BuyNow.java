package com.ibm.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class BuyNow
 */
@WebServlet("/BuyNow")
public class BuyNow extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public BuyNow() {
        super();
        // TODO Auto-generated constructor stub
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
try(PrintWriter out = response.getWriter()) {
			
			int quantity = Integer.parseInt(request.getParameter("quan"));
			//int duration = Integer.parseInt(request.getParameter("days"));
			int pid = Integer.parseInt(request.getParameter("product_id"));
			double price = Double.parseDouble(request.getParameter("price"));
			String productname = request.getParameter("product_name");
			boolean secondhandproduct = Boolean.parseBoolean(request.getParameter("secondhandproduct"));
			//double totalprice = price * quantity * duration;
			double totalprice = price * quantity;
			
			
			request.setAttribute("totalprice", totalprice);
			request.setAttribute("pid", pid);
			request.setAttribute("pname", productname);
			//request.setAttribute("days", duration);
			request.setAttribute("quantity", quantity);
			request.setAttribute("secondhandproduct", secondhandproduct);
			request.getRequestDispatcher("confirmOrder.jsp").forward(request, response);
			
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
