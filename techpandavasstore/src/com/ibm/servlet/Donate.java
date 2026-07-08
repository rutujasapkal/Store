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

import com.ibm.dbconnect.DonateConnect;
import com.ibm.dbconnect.RentalDBConnect;

/**
 * Servlet implementation class Donate
 */
@WebServlet("/Donate")
@MultipartConfig
public class Donate extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Donate() {
        super();
        // TODO Auto-generated constructor stub
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try (PrintWriter out = response.getWriter()) {
			response.setContentType("text/html");
			//String category = request.getParameter("Category");
			String pname = request.getParameter("pname");
			//String prc = request.getParameter("price");
			String qt = request.getParameter("quantity");
			String country = request.getParameter("country");
			String state = request.getParameter("state");
			String city = request.getParameter("city");
			String pincode = request.getParameter("pincode");
			String charity = request.getParameter("charity");
			String area = request.getParameter("area");
			//String contactno = request.getParameter("contactno");
			//String email = request.getParameter("email");
			//String city = request.getParameter("city");

			//double price = Double.parseDouble(prc);
			int quantity = Integer.parseInt(qt);
			//int duration = Integer.parseInt(dur);

			/*out.println(pname);
			out.println(qt);
			out.println(charityname);
			out.println(charityaddress);*/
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
				  out.println("<title>Order Placed</title>");
				  out.println("<style>");     // start style
				  // enclose style attributes withing the <style> </style> elements
				  out.println("body {");        // note leading brace
				  //out.println("color:blue;");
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
				  out.println("<body><br/><br/><br/><br/><br/><br/><br/><br/><br/><br/><br/><br/><br/><br/>");
				out.println("Thank you for your contribution!! <br/><br/> Your product will reach selected address soon!! Stay Tuned!!");
				out.println("<br/><br/><a href='./home.jsp'>Continue Shopping</a>");
				out.println("</body></html>");
				
			} else {
				out.println("error!!");
			}

			String insertquery = "insert into donation (id,product_name,quantity,product_image,country,state,city,charity,pincode,area)" + " values(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
			String maxuserquery = "select max(id)+1 from donation";

			Connection con = DonateConnect.initializeDB();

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
			st.setInt(3, quantity);
			st.setBlob(4, ins);
			st.setString(5, country);
			st.setString(6, state);
			st.setString(7, city);
			st.setString(8, charity);
			st.setString(9, pincode);
			st.setString(10, area);
			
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
