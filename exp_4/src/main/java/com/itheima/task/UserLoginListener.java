package com.itheima.task;

import jakarta.servlet.ServletContext;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

@WebListener
public class UserLoginListener implements HttpSessionListener {
    
    @Override
    public void sessionCreated(HttpSessionEvent se) {
        // 获取ServletContext
        ServletContext servletContext = se.getSession().getServletContext();
        
        // 从ServletContext中获取登录次数
        Integer loginCount = (Integer) servletContext.getAttribute("loginCount");
        
        // 如果未获取到，则初始化为0
        if (loginCount == null) {
            loginCount = 0;
        }
        
        // 登录次数加1
        loginCount++;
        
        // 将新的登录次数存回ServletContext
        servletContext.setAttribute("loginCount", loginCount);
    }
    
    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        // Session销毁时不需要处理
    }
}
