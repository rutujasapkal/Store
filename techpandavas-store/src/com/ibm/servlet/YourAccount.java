package com.ibm.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.ibm.dao.UserDAO;
import com.ibm.dbconnect.UserDBConnect;
import com.ibm.model.User;

/**
 * Servlet implementation class YourAccount
 */
@WebServlet("/youraccount")
public class YourAccount extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public YourAccount() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try(PrintWriter out = response.getWriter()){
		
			String id = request.getParameter("id");
			int uid = Integer.parseInt(id);
			
			UserDAO userDao = new UserDAO();
			User user = userDao.getAccount(uid);
			String destPage = "login.jsp";
			
			if (user != null) {
                HttpSession session = request.getSession();
                session.setAttribute("user", user);
                /*session.setAttribute("id", id);*/
                request.setAttribute("id", id);
                //String mail = user.getEmail();
                request.setAttribute("id", id);
                destPage = "yourAccount.jsp";
                
                response.sendRedirect(destPage+"?id="+id);
			}
			String sql = "select * from Users where UserID='" + id + "'";

			Connection con = UserDBConnect.initializeDB();
			PreparedStatement ps = con.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				//user = new User(id, sql, sql, sql, sql, sql);
				user.setFirstname(rs.getString("firstname"));
				user.setLastname(rs.getString("lastname"));
				user.setEmail(rs.getString("email"));
				user.setContactno(rs.getString("contactno"));
				user.setRentalProductID(rs.getString("RentalProductID"));
				user.setProductID(rs.getString("RentalProductID"));
			}

			con.close();
			
			
	}catch (Exception e) {
		// TODO: handle exception
	}

	}
	
	
}
