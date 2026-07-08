package com.ibm.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ibm.dbconnect.OrdersConnect;
import com.ibm.dbconnect.RentalDBConnect;

/**
 * Servlet implementation class ReturnProduct
 */
@WebServlet("/ReturnProduct")
public class ReturnProduct extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
  
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try(PrintWriter out = response.getWriter()){
			response.setContentType("text/html");
			int orderid = Integer.parseInt(request.getParameter("orderid"));
			int pid = Integer.parseInt(request.getParameter("pid"));
			int quantity = Integer.parseInt(request.getParameter("quantity"));
			
			String updatequantity = "Update RentalProducts SET quantity=quantity+ ? WHERE product_id= ?";
			String updateorders = "Update orders SET rentalretured = true where orderid = ?";
			Connection conn = OrdersConnect.initializeDB();
			Connection con = RentalDBConnect.initializeDB();
			PreparedStatement ps = con.prepareStatement(updatequantity);
			ps.setInt(1, quantity);
			ps.setInt(2, pid);
			int i = ps.executeUpdate();
			
			if(i == 0){
				out.println("Error occured while returning product!!");
			}
			else{
				PreparedStatement st = conn.prepareStatement(updateorders);
				st.setInt(1, orderid);
				st.executeUpdate();
				
				
				out.println("<!DOCTYPE html>");
				  out.println("<html>");
				  out.println("<head>");
				  out.println("<meta charset=\"utf-8\">");  // escape the quote marks
				  out.println("<title>Reverse Pickup Success</title>");
				  out.println("<style>");     // start style
				  // enclose style attributes withing the <style> </style> elements
				  out.println("body {");        // note leading brace
				  out.println("color:blue;");
				  out.println("text-align:center;");
				  out.println("background-image:url(Images/image111.webp);");
				  out.println("background-size:cover;");
				  out.println("background-repeat:no-repeat;");
				  out.println("}");          // note trailing brace for h1 style
				  // add styles for other elements here using similar structure
				  // note that separate lines are used for clarity -
				  // all of the above could be one println
				  out.println("</style>");  // terminate style
				  out.println("</head>");
				  out.println("<body><br/><br/><br/><br/><br/><br/><br/><br/><br/><br/><br/>");
				out.println("Reverse pickup generated for Order "+orderid+" on "+ request.getParameter("pickupdate")+" from address : "+request.getParameter("address"));
				out.println("<br/><br/><a href='./home.jsp'>Continue Shopping</a>");
				out.println("</body></html>");
				
			}
			
			
		}catch(Exception e){
			e.printStackTrace();
		}
	}

}
