package com.ibm.servlet;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.imageio.ImageIO;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import com.ibm.dbconnect.ProductsDBConnect;
import com.ibm.dbconnect.RentalDBConnect;

/**
 * Servlet implementation class SellProducts
 */
@WebServlet("/SellProducts")
@MultipartConfig
public class SellProducts extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SellProducts() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try (PrintWriter out = response.getWriter()) {
			response.setContentType("text/html");
			String secondhand = request.getParameter("secondhandproduct");
			String category = request.getParameter("Category");
			String pname = request.getParameter("productname");
			String description = request.getParameter("description");
			String prc = request.getParameter("price");
			String qt = request.getParameter("quantity");
			//String dur = request.getParameter("duration");
			String ownername = request.getParameter("ownername");
			String contactno = request.getParameter("contactno");
			String email = request.getParameter("email");
			String city = request.getParameter("city");
			boolean secondhandproduct;

			if(secondhand.equals("yes")){
			secondhandproduct = true;
			}else{
			secondhandproduct = false;
			}
			double price = Double.parseDouble(prc);
			int quantity = Integer.parseInt(qt);
			//int duration = Integer.parseInt(dur);

			Part part = request.getPart("file");
			String fileName = part.getSubmittedFileName();
			//out.println(fileName);
			String path = getServletContext().getRealPath("" + "Images" + File.separator + "Sell" + File.separator + fileName);

			InputStream is = part.getInputStream();
			boolean a = uploadImage(is, path);
			if (a) {
				//out.println("Image Uploaded successfully to this directory : " + path);
				
				out.println("<!DOCTYPE html>");
				  out.println("<html>");
				  out.println("<head>");
				  out.println("<meta charset=\"utf-8\">");  // escape the quote marks
				  out.println("<title>Success</title>");
				  out.println("<style>");     // start style
				  // enclose style attributes withing the <style> </style> elements
				  out.println("body {");        // note leading brace
				  out.println("color:blue;");
				  out.println("background-image:url(Images/img3.jpg);");
				  out.println("}");          // note trailing brace for h1 style
				  // add styles for other elements here using similar structure
				  // note that separate lines are used for clarity -
				  // all of the above could be one println
				  out.println("</style>");  // terminate style
				  out.println("</head>");
				  out.println("<body>");
				out.println("Thank you!! <br/><br/> Your product is uploaded successfully!");
				out.println("<br/><br/><a href='./home.jsp'>Continue Shopping</a>");
				out.println("</body></html>");
				
			} else {
				out.println("error!!");
			}

			String insertquery = "insert into Products (product_id,product_name,price,quantity,product_image,ownername,contactno,email,city,secondhandproduct,category,description)"
					+ " values(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
			String maxuserquery = "select max(product_id)+1 from Products";

			Connection con = ProductsDBConnect.initializeDB();

			PreparedStatement ps1 = con.prepareStatement(maxuserquery);
			ResultSet rs = ps1.executeQuery();
			int pid = 0;
			if (rs.next()) {
				int prodid = rs.getInt(1);
				if (prodid == 0) {
					pid = 1;
				} else {
					pid = prodid;
				}

			}

			File f = new File(path);
			InputStream ins = new FileInputStream(f);

			PreparedStatement st = con.prepareStatement(insertquery);
			st.setInt(1, pid);
			st.setString(2, pname);
			st.setDouble(3, price);
			st.setInt(4, quantity);
			st.setBlob(5, ins);
			st.setString(6, ownername);
			st.setString(7, contactno);
			st.setString(8, email);
			st.setString(9, city);
			st.setBoolean(10, secondhandproduct);
			st.setString(11, category);
			st.setString(12, description);
			
			
			st.executeUpdate();

			st.close();
			ps1.close();
			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public boolean uploadImage(InputStream is, String path) {
		boolean test = false;
		try {
			/*
			 * byte[] byt = new byte[is.available()]; is.read(); OutputStream
			 * fops = new FileOutputStream(path); fops.write(byt); fops.flush();
			 * fops.close();
			 */

			BufferedImage image = ImageIO.read(is);
			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			ImageIO.write(image, "jpg", bos);
			byte[] data = bos.toByteArray();
			ByteArrayInputStream bis = new ByteArrayInputStream(data);
			BufferedImage bImage2 = ImageIO.read(bis);
			ImageIO.write(bImage2, "jpg", new File(path));

			test = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return test;
	}

}
