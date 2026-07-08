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

import org.omg.CosNaming.IstringHelper;

import com.ibm.dbconnect.ProductsDBConnect;
import com.ibm.dbconnect.UserDBConnect;

/**
 * Servlet implementation class SearchProducts
 */
@WebServlet("/SearchProducts")
public class SearchProducts extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SearchProducts() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try{
			String search = request.getParameter("search");
			request.setAttribute("search", search);
			request.getRequestDispatcher("searchresult.jsp").forward(request, response);
			
		/*String word = request.getParameter("search");
		//String findquery = "select * from products where upper(product_name) like upper('%"+word+"%') or upper(product_name) like upper('"+word+"%') or upper(product_name) like upper('%"+word+"')";
		String findquery = "select * from products where upper(product_name) like upper('%"+word+"') or upper(product_name) like upper('%"+word+"%') or upper(product_name) like upper('"+word+"%')";
		PrintWriter out = response.getWriter();
		out.write("<html><body>");
		
		Connection conn = ProductsDBConnect.initializeDB();
		PreparedStatement ps1 = conn.prepareStatement(findquery);
		ResultSet rs = ps1.executeQuery();
		do{
		if (rs.next()) {
			String productname = rs.getString(2);
			double price = rs.getDouble(3);
			String imageurl = ""+rs.getString(4)+"";
		
			out.write(productname);
			out.write(String.valueOf(price));
			//String image = "<a href="+imageurl+"><img src="+imageurl+"width="+ch+"150"+ch+" height="+ch+"70"+ch+"></a>";
			out.write("<img src="+imageurl+"alt="+productname+">");
			
			request.setAttribute("ProductName", productname);
			request.setAttribute("Price", String.valueOf(price));
			request.setAttribute("Image", imageurl);
			
			
			request.getRequestDispatcher("searchresult.jsp").forward(request, response);
			

		}}
		while(rs!=null);
		out.write("<html><body>");
*/
		}
		catch(Exception e){
			e.printStackTrace();
		}
			
			/*String word = request.getParameter("search");
			
			if(word.contains("clothes")){
				response.sendRedirect("Clothes.html");
			}
			else if(word.contains("jewellery")){
				response.sendRedirect("jewellery.html");
			}
			if(word.contains("cars")){
				response.sendRedirect("cars.html");
			}
			if(word.contains("appliance")||word.contains("home")){
				response.sendRedirect("appliances.html");
			}*/
	}

}
