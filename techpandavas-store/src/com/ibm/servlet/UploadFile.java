package com.ibm.servlet;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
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

import com.ibm.dbconnect.RentalDBConnect;

/**
 * Servlet implementation class UploadFile
 */
@WebServlet("/UploadFile")
@MultipartConfig
public class UploadFile extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public UploadFile() {
		super();
		// TODO Auto-generated constructor stub
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try (PrintWriter out = response.getWriter()) {
			response.setContentType("text/html");
			String category = request.getParameter("Category");
			String pname = request.getParameter("productname");
			String prc = request.getParameter("price");
			String qt = request.getParameter("quantity");
			String dur = request.getParameter("duration");
			String ownername = request.getParameter("ownername");
			String contactno = request.getParameter("contactno");
			String email = request.getParameter("email");
			String city = request.getParameter("city");

			double price = Double.parseDouble(prc);
			int quantity = Integer.parseInt(qt);
			int duration = Integer.parseInt(dur);

			Part part = request.getPart("file");
			String fileName = part.getSubmittedFileName();
			//out.println(fileName);
			String path = getServletContext().getRealPath("" + "Images" + File.separator + fileName);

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

			String insertquery = "insert into RentalProducts (product_id,category,product_name,price,quantity,duration,product_image,ownername,contactno,email,city)"
					+ " values(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
			String maxuserquery = "select max(product_id)+1 from RentalProducts";

			Connection con = RentalDBConnect.initializeDB();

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
			st.setString(2, category);
			st.setString(3, pname);
			st.setDouble(4, price);
			st.setInt(5, quantity);
			st.setInt(6, duration);
			st.setBlob(7, ins);
			st.setString(8, ownername);
			st.setString(9, contactno);
			st.setString(10, email);
			st.setString(11, city);
			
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
