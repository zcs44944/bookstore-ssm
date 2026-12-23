package com.bookStore.admin.filter;


import com.bookStore.commons.beans.User;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class LoginInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String requestURI = request.getRequestURI();
        if (requestURI.endsWith("/login.do")){
            return true;
        }
        User login_user = (User) request.getSession().getAttribute("login_user");
        if (login_user != null){
            return true;
        }else {
            request.setAttribute("login_error","您还未登录，请登录后访问！");
            request.getRequestDispatcher("/index.jsp").forward(request,response);
            return false;
        }

    }
}
