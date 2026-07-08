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

import org.omg.PortableServer.REQUEST_PROCESSING_POLICY_ID;

import com.ibm.dbconnect.CartConnect;

/**
 * Servlet implementation class DeleteItem
 */
@WebServlet("/DeleteItem")
public class DeleteItem extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DeleteItem() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try(PrintWriter out = response.getWriter()){
		int id = Integer.parseInt(request.getParameter("id"));
		//int quantity = Integer.parseInt(request.getParameter("quan"));
		String sql = "delete from usercart where product_id="+id;
		out.println(id);
		Connection con = CartConnect.initializeDB();
		PreparedStatement ps = con.prepareStatement(sql);
		out.println("Deleting from DB");
		ps.executeUpdate();
		ps.close();
		con.close();
		request.getRequestDispatcher("YourCart.jsp").forward(request, response);
		}
		catch(Exception e){
			
		}
	}

}
