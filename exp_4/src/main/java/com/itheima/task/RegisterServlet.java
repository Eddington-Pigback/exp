package com.itheima.task;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 设置请求和响应的编码
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");

        // 获取表单数据
        String userName = req.getParameter("username");
        String password = req.getParameter("password");
        String gender = req.getParameter("gender");
        String[] style = req.getParameterValues("style");
        String phone = req.getParameter("phone");
        String address = req.getParameter("address");

        // 创建User对象
        User user = new User(userName, password);
        user.setGender(gender);
        user.setStyle(style);
        user.setPhone(phone);
        user.setAddress(address);

        // 从ServletContext中获取HashMap，如果不存在则创建
        HashMap<String, User> userMap = (HashMap<String, User>) getServletContext().getAttribute("userMap");
        if (userMap == null) {
            userMap = new HashMap<>();
            getServletContext().setAttribute("userMap", userMap);
        }

        // 获取输出流，用于输出JavaScript脚本
        PrintWriter out = resp.getWriter();

        // 检查用户名是否已存在
        if (userMap.containsKey(userName)) {
            out.println("<script>alert('用户名已存在，不能重复！'); window.location.href='/chapter03/html/register.html';</script>");
        } else {
            // 注册成功，将用户信息添加到HashMap中
            userMap.put(userName, user);
            out.println("<script>alert('用户 " + userName + " 注册成功！'); window.location.href='/chapter03/html/login.html';</script>");
        }

        out.flush();
        out.close();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }
}
