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

import com.ibm.dbconnect.CartConnect;
import com.ibm.dbconnect.OrdersConnect;
import com.ibm.dbconnect.ProductsDBConnect;
import com.ibm.dbconnect.UserDBConnect;

/**
 * Servlet implementation class Checkout
 */
@WebServlet("/Checkout")
@MultipartConfig
public class Checkout extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Checkout() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		try(PrintWriter out = response.getWriter()){
			

			response.setContentType("text/html");
			String email = request.getParameter("email");
			String password = request.getParameter("psw");
			/*String prodid = null;
			String getpid = null;*/
			int quantity = 0;
			String productname = null;
			double totalamount;
			int orderid = 0;
			int pid = 0;
			String address = request.getParameter("address");
			Part part = request.getPart("idproof");
			String fileName = part.getSubmittedFileName();
			String path = getServletContext().getRealPath("" + "Images" + File.separator + fileName);
			InputStream is = part.getInputStream();
			uploadImage(is, path);
			
			
			String usql = "SELECT * FROM users WHERE email = ? and password = ?";
			String getid = "select * from usercart";
			String maxorder = "select max(orderid)+1 from Orders";
			String updateorder = "INSERT INTO Orders(orderid,useremail,pid,productname,quantity,totalamount,shippingaddress,idproof) VALUES	(?, ?, ?, ?, ?, ?, ?, ?)";
			String sql = "UPDATE Products SET quantity=quantity- ? WHERE product_id= ?";
			String clearcart = "DELETE FROM usercart";
			
			
			Connection ucon = UserDBConnect.initializeDB();
			Connection ccon = CartConnect.initializeDB();
			Connection ocon = OrdersConnect.initializeDB();
			Connection pcon = ProductsDBConnect.initializeDB();
			
			PreparedStatement ups = ucon.prepareStatement(usql);
			ups.setString(1, email);
			ups.setString(2, password);
			ResultSet urs = ups.executeQuery();
			if(urs.next()){
				
				
				PreparedStatement cst = ccon.prepareStatement(getid);
				ResultSet crs = cst.executeQuery();
				while(crs.next()){
					pid = crs.getInt("product_id");
					//getpid = String.valueOf(getprodid);
					quantity = crs.getInt("quantity");
					productname = crs.getString("product_name");
					totalamount = crs.getDouble("price");
					
					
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
				ps2.setString(4, productname);
				ps2.setInt(5, quantity);
				ps2.setDouble(6, totalamount);
				ps2.setString(7, address);
				ps2.setBlob(8, is);
				ps2.executeUpdate();
				
				
				
				PreparedStatement pps = pcon.prepareStatement(sql);
				pps.setInt(1, quantity);
				pps.setInt(2, pid);
				pps.executeUpdate();
				
				ps1.close();
				ps2.close();
				pps.close();
				
				}
				//out.println("<html><head><meta charset=\"utf-8\"><style></head><body>");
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
				out.println("Order Placed Successsfully!!");
				out.println("<br/><br/><a href='./home.jsp'>Continue Shopping</a>");
				out.println("</body></html>");
				
				PreparedStatement clearst = ccon.prepareStatement(clearcart);
				clearst.executeUpdate();
				
				cst.close();
				clearst.close();
				
			}
			else{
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
				  out.println("<body><br/><br/><br/><br/><br/><br/><br/><br/><br/><br/><br/><h3>");
				out.println("User does not exist!! Please check your Email and Password or <a href='./registration.jsp'>Sign Up!!");
				out.println("</h3></body></html>");
				
/*				out.println("<html><body>");
				out.println("<div><span onclick=this.parentElement.style.display='none';>&times;</span><strong>User does not exist!!</strong> Please check your Email and Password or <a href='./registration.jsp'>Sign Up!!</div>");
			    out.println("<script type=\"text/javascript\">");		    
				out.println("alert(User does not exist!! Please check your Email and Password or <a href='./registration.jsp'>Sign Up!!)");
				out.println("</script>");
				out.println("</body></html>");*/
			}
			
			
			ucon.close();
			ccon.close();
			ocon.close();
			pcon.close();
			
			
			
			
			
			
			
			
			
			
			/*
			response.setContentType("text/html");
			String email = request.getParameter("email");
			String password = request.getParameter("psw");
			String prodid = null;
			String getpid = null;
			int quantity = 0;
			
			String usql = "SELECT * FROM users WHERE email = ? and password = ?";
			String usql1 = "UPDATE Users SET ProductID= ? WHERE email= ?";
			String usql2 = "SELECT ProductID FROM Users WHERE email= ?";
			String sql = "UPDATE Products SET quantity=quantity- ? WHERE product_id= ?";
			String getid = "select * from usercart";
			String clearcart = "DELETE FROM usercart";
			
			
			Connection ucon = UserDBConnect.initializeDB();
			PreparedStatement ups = ucon.prepareStatement(usql);
			ups.setString(1, email);
			ups.setString(2, password);
			ResultSet urs = ups.executeQuery();
			if(urs.next()){
				
				Connection ccon = CartConnect.initializeDB();
				PreparedStatement cst = ccon.prepareStatement(getid);
				ResultSet crs = cst.executeQuery();
				while(crs.next()){
					int getprodid = crs.getInt("product_id");
					getpid = String.valueOf(getprodid);
					quantity = crs.getInt("quantity");
					//prodid = getpid.concat(",");
				
				
				
				PreparedStatement ps2 = ucon.prepareStatement(usql2);
				ps2.setString(1, email);
				ResultSet rs = ps2.executeQuery();
				while(rs.next()){
					String productid =rs.getString("ProductID");
					if(productid == null){
						prodid = getpid;
					}
					else{
						prodid = productid.concat(",").concat(getpid);
					}
					//System.out.println(prodid);
					//prodid = productid.concat(",");
				}
				
				PreparedStatement ps1 = ucon.prepareStatement(usql1);
				//ps1.setInt(1, pid);
				ps1.setString(1, prodid);
				ps1.setString(2, email);
				ps1.executeUpdate();
				
				Connection pcon = ProductsDBConnect.initializeDB();
				PreparedStatement pps = pcon.prepareStatement(sql);
				pps.setInt(1, quantity);
				pps.setInt(2, getprodid);
				pps.executeUpdate();
				}
				//out.println("<html><head><meta charset=\"utf-8\"><style></head><body>");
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
				out.println("Order Placed Successsfully!!");
				out.println("<br/><br/><a href='./home.jsp'>Continue Shopping</a>");
				out.println("</body></html>");
				
				PreparedStatement clearst = ccon.prepareStatement(clearcart);
				clearst.executeUpdate();
				
				
			}
			else{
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
				  out.println("<body><br/><br/><br/><br/><br/><br/><br/><br/><br/><br/><br/><h3>");
				out.println("User does not exist!! Please check your Email and Password or <a href='./registration.jsp'>Sign Up!!");
				out.println("</h3></body></html>");
				
				out.println("<html><body>");
				out.println("<div><span onclick=this.parentElement.style.display='none';>&times;</span><strong>User does not exist!!</strong> Please check your Email and Password or <a href='./registration.jsp'>Sign Up!!</div>");
			    out.println("<script type=\"text/javascript\">");		    
				out.println("alert(User does not exist!! Please check your Email and Password or <a href='./registration.jsp'>Sign Up!!)");
				out.println("</script>");
				out.println("</body></html>");
			}
			
			
			
			*/
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		/*try(PrintWriter out = response.getWriter()){
			String email = request.getParameter("email");
	        String password = request.getParameter("psw");

        	String name   = email.substring(0, email.lastIndexOf("@"));
        	System.out.println(name);
	        
	        String sql = "SELECT * FROM INFORMATION_SCHEMA.TABLES WHERE TABLE_NAME = ?";
	        String getprodid = "select product_id from usercart;";
	        String insert = "INSERT INTO ? (product_id) VALUES ( ? )";
	        String create = "CREATE TABLE ? (product_id int)";
	       // String aa = request.getParameter("id");
	        UserDAO userDao = new UserDAO();
	        User user = userDao.checkLogin(email, password);
	        
	        if(user == null){
	        	request.setAttribute("user", "no");
	        	request.getRequestDispatcher("CheckUser.jsp").forward(request, response);
	        }
	        else{
	        	out.println("order placed!");
	        	
	        	Connection con = OrdersConnect.initializeDB();
	        	PreparedStatement ps = con.prepareStatement(sql);
	        	ps.setString(1, name);
	        	PreparedStatement ps2 = con.prepareStatement(insert);
	        	ps2.setString(1, name);
	        	ResultSet rs = ps.executeQuery();
	        	
	        	
	        	if(rs.next()){
	        		Connection conn = CartConnect.initializeDB();
	        		PreparedStatement st = conn.prepareStatement(getprodid);
	        		
	        		ResultSet rs1 = st.executeQuery();
	        		while(rs.next()){
	        			int id = rs1.getInt("product_id");
	        			ps2.setInt(2, id);
	        			ps2.executeUpdate();
	        			out.println("Updated in table"+id);
	        		}
	        		
	        	}
	        	else{
	        		PreparedStatement ps3 = con.prepareStatement(create);
	        		ps.setString(1, name);
	        		ps3.executeUpdate();
	        		Connection conn = CartConnect.initializeDB();
	        		PreparedStatement st = conn.prepareStatement(getprodid);
	        		
	        		ResultSet rs1 = st.executeQuery();
	        		while(rs.next()){
	        			int id = rs1.getInt("product_id");
	        			ps2.setInt(2, id);
	        			ps2.executeUpdate();
	        		}
	        	ps3.close();
	        	}
	        	
	        con.close();
	        ps.close();
	        ps2.close();
	        //conn.close();
	        //st.close();
	        
	        }
			
		}catch (Exception e) {
			e.printStackTrace();
		}*/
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
