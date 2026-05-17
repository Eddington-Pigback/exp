package com.itheima.task;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/visitCount")
public class VisitCountServlet extends HttpServlet {
    
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 设置响应编码和类型
        resp.setContentType("text/plain;charset=UTF-8");
        
        // 获取ServletContext
        ServletContext servletContext = getServletContext();
        
        // 从ServletContext中获取登录次数
        Integer loginCount = (Integer) servletContext.getAttribute("loginCount");
        
        // 如果未获取到则返回0
        if (loginCount == null) {
            loginCount = 0;
        }
        
        // 输出登录次数
        PrintWriter out = resp.getWriter();
        out.print(loginCount);
        out.flush();
        out.close();
    }
}
