package com.inventory.servlet;

import java.io.IOException;
import com.inventory.dao.ProductDAO;
import com.inventory.model.Product;

import jakarta.servlet.http.*;

public class EditProductServlet extends HttpServlet {

	protected void doGet(HttpServletRequest req, HttpServletResponse res)
			throws IOException {
		
		try {
			int id = Integer.parseInt(req.getParameter("id"));
			
			ProductDAO dao = new ProductDAO();
			Product p = dao.getProductById(id);
			
			req.setAttribute("product", p);
			req.getRequestDispatcher("updateProduct.jsp").forward(req, res);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
