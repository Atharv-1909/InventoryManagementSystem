package com.inventory.servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.inventory.dao.ProductDAO;
import com.inventory.model.Product;

public class AddProductServlet extends HttpServlet {

	protected void doPost(HttpServletRequest req, HttpServletResponse res)
	        throws ServletException, IOException {

	    try {
	        res.getWriter().println("Servlet reached");  //  DEBUG

	        String name = req.getParameter("name");
	        int quantity = Integer.parseInt(req.getParameter("quantity"));
	        double price = Double.parseDouble(req.getParameter("price"));

	        Product p = new Product(name, quantity, price);
	        new ProductDAO().insertProduct(p);

	        res.sendRedirect("viewProducts");

	    } catch (Exception e) {
	        e.printStackTrace();
	        res.getWriter().println("ERROR: " + e.getMessage()); //  SHOW ERROR
	    }
	}

}