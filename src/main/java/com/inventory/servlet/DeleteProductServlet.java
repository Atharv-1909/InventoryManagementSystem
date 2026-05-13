package com.inventory.servlet;

import jakarta.servlet.http.*;
import java.io.IOException;
import com.inventory.dao.ProductDAO;

public class DeleteProductServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        try {
            int id = Integer.parseInt(req.getParameter("id"));
            new ProductDAO().deleteProduct(id);

            res.sendRedirect("viewProducts");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}