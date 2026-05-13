package com.inventory.dao;

import java.sql.*;
import java.util.*;
import com.inventory.model.Product;

public class ProductDAO {

	private String url = "jdbc:mysql://localhost:3306/inventory_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private String user = "root";
    private String pass = "root";

    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(url, user, pass);
    }

    public void insertProduct(Product p) throws Exception {
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO products(name, quantity, price) VALUES (?, ?, ?)"
        );

        ps.setString(1, p.getName());
        ps.setInt(2, p.getQuantity());
        ps.setDouble(3, p.getPrice());

        ps.executeUpdate();
        con.close();
    }

    public List<Product> getAllProducts() throws Exception {
        List<Product> list = new ArrayList<>();
        Connection con = getConnection();
        ResultSet rs = con.createStatement().executeQuery("SELECT * FROM products");

        while (rs.next()) {
            list.add(new Product(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getInt("quantity"),
                rs.getDouble("price")
            ));
        }
        con.close();
        return list;
    }

    public void deleteProduct(int id) throws Exception {
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement("DELETE FROM products WHERE id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }


	public Product getProductById(int id)throws Exception {
		Connection con = getConnection();
		PreparedStatement ps = con.prepareStatement("SELECT * FROM products WHERE id=?");
		ps.setInt(1, id);
		ResultSet rs = ps.executeQuery();
		
		Product p=null;
		
		while (rs.next()) {
			
			p = new Product(
					rs.getInt("id"),
					rs.getString("name"),
					rs.getInt("quantity"),
					rs.getDouble("price")
					);
		}
		con.close();
		return p;
	}

	public void updateProduct(Product p)throws Exception {
		
		Connection con = getConnection();
		PreparedStatement ps = con.prepareStatement("UPDATE products SET name=?, quantity=?, price=? WHERE id=?");
		
		ps.setString(1, p.getName());
		ps.setInt(2, p.getQuantity());
		ps.setDouble(3, p.getPrice());
		ps.setInt(4, p.getId());
		
		ps.executeUpdate();
		con.close();
		
	}


}