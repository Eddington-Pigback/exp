package com.itheima.task;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/personal")
public class PersonalServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 设置响应编码
        resp.setContentType("text/html;charset=UTF-8");
        
        // 获取session
        HttpSession session = req.getSession(false);
        
        // 获取输出流
        PrintWriter out = resp.getWriter();
        
        // 检查用户是否登录
        if (session == null || session.getAttribute("currentUser") == null) {
            // 未登录，弹出提示并跳转到登录页面
            out.println("<script>alert('当前未登录，请先登录'); window.location.href='/chapter03/html/login.html';</script>");
        } else {
            // 已登录，转发到personal.html页面
            req.getRequestDispatcher("/html/personal.html").forward(req, resp);
        }
        
        out.flush();
        out.close();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
