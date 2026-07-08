package com.ibm.servlet;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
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
 * Servlet implementation class UploadProducts
 */
@WebServlet("/UploadProducts")
@MultipartConfig
public class UploadProducts extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UploadProducts() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try{
			String pname = request.getParameter("productname");
			String prc = request.getParameter("price");
			String qt = request.getParameter("quantity");
			
			double price = Double.parseDouble(prc);
			int quantity = Integer.parseInt(qt);
			
			Part part = request.getPart("file");
			String fileName = part.getSubmittedFileName();
			String path = getServletContext().getRealPath("" + "Images" + File.separator + fileName);
			
			InputStream is = part.getInputStream();
			boolean a = uploadImage(is, path);
			
			
			String insertquery = "insert into Products (product_id,product_name,price,quantity,product_image,secondhandproduct)" + " values(?, ?, ?, ?, ?, 0)";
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
			
			st.executeUpdate();

			st.close();
			ps1.close();
			con.close();
			
		}catch (Exception e) {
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
