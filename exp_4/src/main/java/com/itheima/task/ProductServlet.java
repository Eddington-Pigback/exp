package com.itheima.task;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.itheima.dao.ProductDao;
import com.itheima.model.Product;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {

    private final ProductDao productDao = new ProductDao();

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");

        PrintWriter out = resp.getWriter();

        try {
            // 从数据库读取商品数据
            List<Product> productList = productDao.findAll();
            getServletContext().log("从数据库获取到 " + productList.size() + " 条商品记录");

            // 转换为前端需要的格式
            List<Map<String, Object>> products = new ArrayList<>();
            for (Product p : productList) {
                Map<String, Object> product = new HashMap<>();
                product.put("id", p.getId());
                product.put("name", p.getPname());
                product.put("description", p.getDescription());
                product.put("price", p.getPrice() == null ? 0.0 : p.getPrice().doubleValue());
                product.put("image", p.getImgpath());
                products.add(product);
            }

            // 使用 Jackson 将商品列表转换为 JSON 并返回
            ObjectMapper mapper = new ObjectMapper();
            String json = mapper.writeValueAsString(products);
            System.out.println("返回商品JSON: " + json);
            out.write(json);
            out.flush();
        } catch (Exception e) {
            // 记录错误日志
            getServletContext().log("获取商品数据失败: " + e.getMessage(), e);
            e.printStackTrace();
            // 返回错误信息
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            String errorMsg = e.getMessage() != null ? e.getMessage() : e.getClass().getName();
            out.write("{\"error\":\"获取商品数据失败\",\"message\":\"" + errorMsg + "\"}");
        }
    }
}
