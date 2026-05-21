package com.itheima.task;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");

        List<Map<String, Object>> products = new ArrayList<>();

        // 从 classpath 读取 products.txt 文件
        InputStream is = getClass().getClassLoader().getResourceAsStream("products.txt");
        if (is != null) {
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
                String line;
                boolean isFirstLine = true;
                while ((line = reader.readLine()) != null) {
                    // 跳过表头行
                    if (isFirstLine) {
                        isFirstLine = false;
                        continue;
                    }
                    // 按制表符分割
                    String[] parts = line.split("\t");
                    if (parts.length >= 5) {
                        Map<String, Object> product = new HashMap<>();
                        product.put("id", Integer.parseInt(parts[0].trim()));
                        product.put("name", parts[1].trim());
                        product.put("description", parts[2].trim());
                        product.put("price", Double.parseDouble(parts[3].trim()));
                        product.put("image", parts[4].trim());
                        products.add(product);
                    }
                }
            }
        }

        // 使用 Jackson 将商品列表转换为 JSON 并返回
        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(products);
        resp.getWriter().write(json);
    }
}
