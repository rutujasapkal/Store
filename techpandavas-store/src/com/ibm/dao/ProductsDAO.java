package com.ibm.dao;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.sql.Blob;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Base64;

import com.ibm.dbconnect.ProductsDBConnect;
import com.ibm.model.Products;

public class ProductsDAO {

	public Products get() {
		Products product = null;
		
		String sql = "SELECT * FROM products WHERE product_id = 9";
		
		try{
			Connection con = ProductsDBConnect.initializeDB();
			PreparedStatement st = con.prepareStatement(sql);
			ResultSet result = st.executeQuery();
			
			if(result.next()){
				product = new Products();

				String productname = result.getString(2);
				Double cost = result.getDouble(3);
				String price = cost.toString();
				int quantity = result.getInt(5);
				Blob blob = result.getBlob(4);
				
				InputStream inputStream = blob.getBinaryStream();
                ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                byte[] buffer = new byte[4096];
                int bytesRead = -1;
                 
                while ((bytesRead = inputStream.read(buffer)) != -1) {
                    outputStream.write(buffer, 0, bytesRead);                  
                }
                byte[] imageBytes = outputStream.toByteArray();
                String image = Base64.getEncoder().encodeToString(imageBytes);
                
                inputStream.close();
                outputStream.close();
                
                product.setProductname(productname);
                product.setPrice(price);
                product.setQuantity(quantity);
                product.setImage(image);
				
			}
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		return product;
	}
}
