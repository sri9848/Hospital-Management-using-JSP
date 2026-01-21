package com.codegnan.controller;

import java.io.IOException;

import com.codegnan.service.UserService;
import com.codegnan.service.UserServiceImpl;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private UserService service=new UserServiceImpl();

    protected void doPost(HttpServletRequest r,HttpServletResponse s)
            throws IOException {

        String role = service.login(
            r.getParameter("username"),
            r.getParameter("password"));

        if(role!=null){
            HttpSession session=r.getSession();
            session.setAttribute("role",role);

            if(role.equals("admin")) s.sendRedirect("admin");
            else if(role.equals("doctor")) s.sendRedirect("doctor");
            else s.sendRedirect("patient");
        } else {
            s.sendRedirect("login.jsp?error=true");
        }
    }
}
