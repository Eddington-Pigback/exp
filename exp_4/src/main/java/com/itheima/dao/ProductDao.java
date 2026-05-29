package com.itheima.dao;

import com.itheima.model.Product;
import com.itheima.utils.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDao {

    public List<Product> findAll() {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT id, pname, description, price, imgpath FROM product";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Product product = new Product();
                product.setId(rs.getInt("id"));
                product.setPname(rs.getString("pname"));
                product.setDescription(rs.getString("description"));
                product.setPrice(rs.getBigDecimal("price"));
                product.setImgpath(rs.getString("imgpath"));
                products.add(product);
                System.out.println("读取商品: " + product.getPname());
            }
        } catch (SQLException e) {
            System.err.println("数据库查询失败: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("数据库查询失败: " + e.getMessage(), e);
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }

        return products;
    }
}
