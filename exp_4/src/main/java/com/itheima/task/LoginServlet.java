package com.itheima.task;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 设置请求和响应的编码
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");

        // 获取表单数据
        String userName = req.getParameter("username");
        String password = req.getParameter("password");

        // 从ServletContext中获取HashMap
        HashMap<String, User> userMap = (HashMap<String, User>) getServletContext().getAttribute("userMap");

        // 获取输出流，用于输出JavaScript脚本
        PrintWriter out = resp.getWriter();

        // 如果HashMap不存在，说明没有注册过用户
        if (userMap == null) {
            out.println("<script>alert('用户名不存在，请注册！'); window.location.href='/chapter03/html/register.html';</script>");
        } else {
            // 检查用户名是否存在
            if (!userMap.containsKey(userName)) {
                out.println("<script>alert('用户名不存在，请注册！'); window.location.href='/chapter03/html/register.html';</script>");
            } else {
                // 用户名存在，检查密码是否正确
                User user = userMap.get(userName);
                if (user.getPassword().equals(password)) {
                    // 登录成功，将用户信息存入session
                    HttpSession session = req.getSession();
                    session.setAttribute("currentUser", user);
                    out.println("<script>alert('登录成功！'); window.location.href='/chapter03/html/product.html';</script>");
                } else {
                    // 密码错误
                    out.println("<script>alert('密码错误！'); window.location.href='/chapter03/html/login.html';</script>");
                }
            }
        }

        out.flush();
        out.close();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }
}
