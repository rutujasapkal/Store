package com.ibm.servlet;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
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

import com.ibm.dbconnect.OrdersConnect;
import com.ibm.dbconnect.RentalDBConnect;
import com.ibm.dbconnect.UserDBConnect;

/**
 * Servlet implementation class PlaceOrder
 */
@WebServlet("/placeorder")
@MultipartConfig
public class PlaceOrder extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public PlaceOrder() {
        super();
        // TODO Auto-generated constructor stub
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		try(PrintWriter out = response.getWriter()){
			response.setContentType("text/html");
			int pid = Integer.parseInt(request.getParameter("id"));
			int quantity = Integer.parseInt(request.getParameter("quantity"));
			String pname = request.getParameter("pname");
			double totalprice = Double.parseDouble(request.getParameter("totalprice")); 
			int days = Integer.parseInt(request.getParameter("days"));
			String email = request.getParameter("email");
			String password = request.getParameter("password");
			String address = request.getParameter("address");
			Part part = request.getPart("idproof");
			String fileName = part.getSubmittedFileName();
			String path = getServletContext().getRealPath("" + "Images" + File.separator + fileName);

			double advanceAmount = totalprice/2;
			//String ownerupi = null;
			
			InputStream is = part.getInputStream();
			uploadImage(is, path);
			
			
			String prodid = null;
			int orderid = 0;
			
			String usql = "SELECT * FROM users WHERE email = ? and password = ?";
			//String usql1 = "UPDATE Users SET RentalProductID= ? WHERE email= ?";
			String maxorder = "select max(orderid)+1 from Orders";
			String updateorder = "INSERT INTO Orders(orderid,useremail,rentalpid,rentalproductname,rentalquantity,rentalduration,rentaltotalamount,rentalretured,shippingaddress,idproof) VALUES	(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
			//String usql2 = "SELECT RentalProductID FROM Users WHERE email= ?";
			String sql = "UPDATE RentalProducts SET quantity=quantity- ? WHERE product_id= ?";
			
			Connection ucon = UserDBConnect.initializeDB();
			Connection ocon = OrdersConnect.initializeDB();
			Connection rcon = RentalDBConnect.initializeDB();
			
			PreparedStatement ups = ucon.prepareStatement(usql);
			ups.setString(1, email);
			ups.setString(2, password);
			ResultSet urs = ups.executeQuery();
			if(urs.next()){
				PreparedStatement ps1 = ocon.prepareStatement(maxorder);
				ResultSet rs1 = ps1.executeQuery();
				
				if (rs1.next()) {
					int maxid = rs1.getInt(1);
					if (maxid == 0) {
						orderid = 1001;
					} else {
						orderid = maxid;
					}

				}
			
				PreparedStatement ps2 = ocon.prepareStatement(updateorder);
				ps2.setInt(1, orderid);
				ps2.setString(2, email);
				ps2.setInt(3, pid);
				ps2.setString(4, pname);
				ps2.setInt(5, quantity);
				ps2.setInt(6, days);
				ps2.setDouble(7, totalprice);
				ps2.setBoolean(8, false);
				ps2.setString(9, address);
				ps2.setBlob(10, is);
				ps2.executeUpdate();
				
				PreparedStatement pps = rcon.prepareStatement(sql);
				pps.setInt(1, quantity);
				pps.setInt(2, pid);
				pps.executeUpdate();
				
				ps1.close();
				ps2.close();
				pps.close();
				
				/*out.println("Order Placed Successsfully!!");
				out.println("<br/><br/><a href='./home.jsp'>Continue Shopping</a>");*/
				out.println("<!DOCTYPE html>");
				  out.println("<html>");
				  out.println("<head>");
				  out.println("<meta charset=\"utf-8\">");  // escape the quote marks
				  out.println("<title>Order Placed</title>");
				  out.println("<style>");     // start style
				  // enclose style attributes withing the <style> </style> elements
				  out.println("body {");        // note leading brace
				  out.println("color:blue;");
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
				  out.println("<body><br/><br/><br/><br/><br/><br/><br/><br/><br/><br/><br/>");
				out.println("Order Placed Successsfully!! Please pay Rs."+advanceAmount+" to UPI address : techpandavasstore@okhdfcbank");
				out.println("<br/><br/><a href='./home.jsp'>Continue Shopping</a>");
				out.println("</body></html>");
			}
			else{
				/*out.println("<html><body>");
				out.println("<div><span onclick=this.parentElement.style.display='none';>&times;</span><strong>User does not exist!!</strong> Please check your Email and Password or <a href='./registration.jsp'>Sign Up!!</div>");
			    out.println("<script type=\"text/javascript\">");		    
				out.println("alert(User does not exist!! Please check your Email and Password or <a href='./registration.jsp'>Sign Up!!)");
				out.println("</script>");
				out.println("</body></html>");*/
				out.println("<!DOCTYPE html>");
				  out.println("<html>");
				  out.println("<head>");
				  out.println("<meta charset=\"utf-8\">");  // escape the quote marks
				  out.println("<title>Order Placed</title>");
				  out.println("<style>");     // start style
				  // enclose style attributes withing the <style> </style> elements
				  out.println("body {");        // note leading brace
				  out.println("color:blue;");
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
				  out.println("<body><br/><br/><br/><br/><br/><br/><br/><br/><br/><br/><br/>");
				out.println("User does not exist!! Please check your Email and Password or <a href='./registration.jsp'>Sign Up!!");
				out.println("</body></html>");
			}
			
			
			
			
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
