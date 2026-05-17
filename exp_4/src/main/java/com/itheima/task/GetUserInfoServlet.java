package com.itheima.task;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/getUserInfo")
public class GetUserInfoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 设置响应编码和类型
        resp.setContentType("application/json;charset=UTF-8");
        
        // 获取session
        HttpSession session = req.getSession(false);
        
        // 获取输出流
        PrintWriter out = resp.getWriter();
        
        // 检查用户是否登录
        if (session == null || session.getAttribute("currentUser") == null) {
            // 未登录，返回错误信息
            out.println("{\"error\": \"未登录\"}");
        } else {
            // 已登录，获取用户信息
            User user = (User) session.getAttribute("currentUser");
            
            // 构建JSON响应
            StringBuilder json = new StringBuilder();
            json.append("{");
            json.append("\"username\":\"").append(user.getUserName()).append("\",");
            
            // 处理性别，将英文转换为中文
            String gender = user.getGender();
            String genderDisplay = "";
            if ("male".equals(gender)) {
                genderDisplay = "男";
            } else if ("female".equals(gender)) {
                genderDisplay = "女";
            } else {
                genderDisplay = gender != null ? gender : "";
            }
            json.append("\"gender\":\"").append(genderDisplay).append("\",");
            
            // 处理风格数组
            json.append("\"style\":\"");
            if (user.getStyle() != null && user.getStyle().length > 0) {
                for (int i = 0; i < user.getStyle().length; i++) {
                    if (i > 0) json.append(",");
                    json.append(user.getStyle()[i]);
                }
            }
            json.append("\",");
            
            json.append("\"phone\":\"").append(user.getPhone() != null ? user.getPhone() : "").append("\",");
            json.append("\"address\":\"").append(user.getAddress() != null ? user.getAddress() : "").append("\"");
            json.append("}");
            
            out.println(json.toString());
        }
        
        out.flush();
        out.close();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
