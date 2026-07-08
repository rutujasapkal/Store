package com.ibm.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ibm.dbconnect.UserDBConnect;

/**
 * Servlet implementation class UserReg
 */
@WebServlet("/UserReg")
public class UserReg extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * Default constructor.
	 */
	public UserReg() {
		// TODO Auto-generated constructor stub
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {

			String fname = request.getParameter("fname");
			String lname = request.getParameter("lname");
			String phone = request.getParameter("phone");
			String email = request.getParameter("email");
			String psw = request.getParameter("psw");
			String pswrepeat = request.getParameter("psw-repeat");
			
			if(!pswrepeat.equals(psw)){
				response.sendRedirect("error.jsp");
			}
			
			else{
			String maxuserquery = "select max(UserID)+1 from Users";
			String insertquery = "insert into Users(UserID,firstname,lastname,email,password,contactno)" + " values(?, ?, ?, ?, ?, ?)";

			int uid = 0;

			Connection con = UserDBConnect.initializeDB();

			PreparedStatement ps1 = con.prepareStatement(maxuserquery);
			ResultSet rs = ps1.executeQuery();
			if (rs.next()) {
				int userid = rs.getInt(1);
				uid = userid;

			}
			String message;

			PreparedStatement st = con.prepareStatement(insertquery);
			st.setInt(1, uid);
			st.setString(2, fname);
			st.setString(3, lname);
			st.setString(4, email);
			st.setString(5, psw);
			st.setString(6, phone);
			int i = st.executeUpdate();
			if (i != 0) {

				message = "Registration Successful";
				PrintWriter out = response.getWriter();
		        request.setAttribute("msg", message);
		        out.println("<script type=\"text/javascript\">");
		        out.println("alert('Success!!')");
		        out.println("</script>");
		        
		      	response.sendRedirect("member.jsp");

			} else {
				message = "Registration failed!";
				request.setAttribute("msg", message);
				response.sendRedirect("error.jsp");

			}

			
			st.close();
			ps1.close();
			con.close();
			}
		} catch (Exception e) {
			e.printStackTrace();

		}

	}

}
