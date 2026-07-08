package com.ibm.servlet;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import com.ibm.dbconnect.RentalDBConnect;

/**
 * Servlet implementation class SaveRental
 */
@WebServlet("/SaveRental")
@MultipartConfig(fileSizeThreshold = 1024 * 1024 * 2, maxFileSize = 1024 * 1024 * 20, maxRequestSize = 1024 * 1024 * 50)
public class SaveRental extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public static final String UPLOAD_DIR = "images";
    public String dbFileName = "";
    
	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public SaveRental() {
		super();
		// TODO Auto-generated constructor stub
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			String q = request.getParameter("quantity");
			int quantity = Integer.parseInt(q);
			String d = request.getParameter("duration");
			int duration = Integer.parseInt(d);
			String p = request.getParameter("price");
			double price = Double.parseDouble(p);
			InputStream inputStream = null;
			
			Part filePart = request.getPart("file");
			if(filePart != null){
				System.out.println(filePart.getName());
	            System.out.println(filePart.getSize());
	            System.out.println(filePart.getContentType());
	            inputStream = filePart.getInputStream();
			}
			
			
			/*String filename = extractFileName(part);
			System.out.println(filename);
			String savePath = "C:\\Users\\0003RR744\\workspace\\Store\\WebContent\\Images\\" + File.separator + filename;
			File fileSaveDir = new File(savePath);
			*/
	        
	        //save in DB
	        String insertquery = "insert into RentalProducts (product_id,product_name,price,quantity,duration,product_image)" + " values(?, ?, ?, ?, ?, ?)";
	        String maxuserquery = "select max(product_id)+1 from RentalProducts";
	        
	        Connection con = RentalDBConnect.initializeDB();
	        
	        PreparedStatement ps1 = con.prepareStatement(maxuserquery);
			ResultSet rs = ps1.executeQuery();
			int pid = 0;
			if (rs.next()) {
				int userid = rs.getInt(1);
				pid = userid;

			}

			PreparedStatement st = con.prepareStatement(insertquery);
			st.setInt(1, pid);
			st.setString(2, "Necklace Set");
			st.setDouble(3, price);;
			st.setInt(4, quantity);
			st.setInt(5, duration);
			st.setBlob(6, inputStream);
			st.executeUpdate();
	        
			st.close();
			ps1.close();
			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private String extractFileName(Part part){
		String contentDisp = part.getHeader("content-disposition");
		String[] items = contentDisp.split(";");
		for(String s : items){
			if(s.trim().startsWith("filname")){
				return s.substring(s.indexOf("=") + 2, s.length() - 1);
			}
		}
		return "";
	}

}
