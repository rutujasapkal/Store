package com.ibm.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Blob;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ibm.dbconnect.CartConnect;
import com.ibm.dbconnect.ProductsDBConnect;

/**
 * Servlet implementation class AddToCart
 */
@WebServlet("/addtocart")
public class AddToCart extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AddToCart() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try(PrintWriter out = response.getWriter()){
		response.setContentType("text/html");
		String id1 = request.getParameter("id");
		int id = Integer.parseInt(id1);
		String page = request.getParameter("page");
		int quantity = Integer.parseInt(request.getParameter("quantity"));
		String useremail = request.getParameter("useremail");
		System.out.println(useremail);
		if(useremail == null){
			/*request.getRequestDispatcher("error.jsp").forward(request, response);*/
			
			out.println("erorr!!");
		}
		
		
		String sql = "SELECT * FROM Products where product_id=" + id;
		String insertquery = "insert into usercart (product_id,product_name,price,quantity,product_image,ownername,contactno,email,city,secondhandproduct,category)" + " values(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
		
		String product_name = null;
		double price;
		//int quantity;
		String ownername = null;
		String contactno = null;
		String email = null;
		String city = null;
		boolean secondhandproduct;
		Blob image;
		String category;
		
		/*String uri = request.getRequestURI();
		String pageName = uri.substring(uri.lastIndexOf("/")+1);*/
		//out.println("Added to Cart"+id+page);
		
		Connection con = ProductsDBConnect.initializeDB();
		PreparedStatement ps = con.prepareStatement(sql);
		ResultSet rs = ps.executeQuery();
		while (rs.next()) {
			product_name = rs.getString("product_name");
			price = rs.getDouble("price");
			//quantity = rs.getInt("quantity");
			//int duration = rs.getInt("duration");
			ownername = rs.getString("ownername");
			contactno = rs.getString("contactno");
			email = rs.getString("email");
			city = rs.getString("city");
			secondhandproduct = rs.getBoolean("secondhandproduct");
			image = rs.getBlob("product_image");
			category = rs.getString("category");
			
			Connection conn = CartConnect.initializeDB();
			PreparedStatement st = conn.prepareStatement(insertquery);
			st.setInt(1, id);
			st.setString(2, product_name);
			st.setDouble(3, price);
			st.setInt(4, quantity);
			st.setBlob(5, image);
			st.setString(6, ownername);
			st.setString(7, contactno);
			st.setString(8, email);
			st.setString(9, city);
			st.setBoolean(10, secondhandproduct);
			st.setString(11, category);
			
			int i = st.executeUpdate();
			if(i!=0){
				st.close();
				conn.close();
				request.getRequestDispatcher(page).forward(request, response);
			}
			else{
				out.println("Error!!!!!!");
			}
			
		}
		
		ps.close();
		con.close();
		
		System.out.println(id+page);
		//request.getRequestDispatcher(page).forward(request, response);
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

}
