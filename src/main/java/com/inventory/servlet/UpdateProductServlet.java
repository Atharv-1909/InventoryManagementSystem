package com.inventory.servlet;

import java.io.IOException;
import com.inventory.dao.ProductDAO;
import com.inventory.model.Product;
import jakarta.servlet.http.*;

public class UpdateProductServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest req, HttpServletResponse res) 
		throws IOException {
		
		try {
			
			res.getWriter().println("Servlet reached");
			int id = Integer.parseInt(req.getParameter("id"));
			String name = req.getParameter("name");
			int quantity = Integer.parseInt(req.getParameter("quantity"));
			double price = Double.parseDouble(req.getParameter("price"));
			
			Product p = new Product(id, name, quantity, price);
			new ProductDAO().updateProduct(p);
			res.sendRedirect("viewProducts");
		
	} catch (Exception e) {
		e.printStackTrace();
		res.getWriter().println("ERROR: " + e.getMessage());
		}
	}
	

}
