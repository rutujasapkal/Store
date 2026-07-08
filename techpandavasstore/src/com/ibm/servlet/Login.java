package com.ibm.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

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
 * Servlet implementation class Login
 */
@WebServlet("/Login")
public class Login extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Login() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	@SuppressWarnings("unused")
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		/*try{
			
		String email = request.getParameter("email");
		//String lname = request.getParameter("lname");
		String password = request.getParameter("password");
		
		String selectquery = "select email,password from Users where email='"+email+"'";
		
		
		
		Connection con = UserDBConnect.initializeDB();		
		PreparedStatement ps = con.prepareStatement(selectquery);
		ResultSet rs = ps.executeQuery();
		
		if(rs.next()){
			String pwd = rs.getString("password");
			//String ln = rs.getString("lastname");
			if(pwd.equals(password)){
				response.sendRedirect("loginsuccess.jsp");
			}
			else{
				response.sendRedirect("error.jsp");
			}
		}
		else{
			response.sendRedirect("error.jsp");
		}
	
		}
		catch(Exception e){
			e.printStackTrace();
		}*/
		
		String email = request.getParameter("email");
        String password = request.getParameter("psw");
        
        UserDAO userDao = new UserDAO();
        
        try {
            User user = userDao.checkLogin(email, password);
            int id = user.getUserid();
            String destPage = "login.jsp";
             
            if (user != null) {
                HttpSession session = request.getSession();
                session.setAttribute("user", user);
                session.setAttribute("email", email);
                destPage = "home.jsp";
                response.sendRedirect(destPage+"?id="+id);
            } else {
                String message = "Invalid email/password";
                request.setAttribute("message", message);
                response.sendRedirect(destPage);
            }
             
            
            //RequestDispatcher dispatcher = request.getRequestDispatcher(destPage);
            //dispatcher.forward(request, response);
             
        } catch (Exception ex) {
            throw new ServletException(ex);
        }
		
		
	}

}
