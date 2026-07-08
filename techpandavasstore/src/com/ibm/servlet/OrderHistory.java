package com.ibm.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ibm.dbconnect.UserDBConnect;

/**
 * Servlet implementation class OrderHistory
 */
@WebServlet("/OrderHistory")
public class OrderHistory extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try(PrintWriter out = response.getWriter()){
			
			int id = Integer.parseInt(request.getParameter("id"));
			out.println(id);
			String mail = null;
			String getusermail = "SELECT email from Users where UserID = ?";
			
			Connection con = UserDBConnect.initializeDB();
			PreparedStatement ps = con.prepareStatement(getusermail);
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if(rs.next()){
				mail = rs.getString("email");
				request.setAttribute("email", mail);
				request.getRequestDispatcher("GetOrderHistory.jsp").forward(request, response);
			}
			rs.close();
			ps.close();
			con.close();
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		
	}

}
