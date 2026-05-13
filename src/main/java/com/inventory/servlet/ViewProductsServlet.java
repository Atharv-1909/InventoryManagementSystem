package com.inventory.servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
import com.inventory.dao.ProductDAO;
import com.inventory.model.Product;

public class ViewProductsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        try {
            List<Product> list = new ProductDAO().getAllProducts();
            req.setAttribute("productList", list);
            req.getRequestDispatcher("viewProducts.jsp").forward(req, res);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}