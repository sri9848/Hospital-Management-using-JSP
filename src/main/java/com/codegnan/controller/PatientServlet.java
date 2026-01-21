package com.codegnan.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/patient")
public class PatientServlet extends HttpServlet {
    protected void doGet(HttpServletRequest r,HttpServletResponse s)
        throws IOException,ServletException {
        r.getRequestDispatcher("patient.jsp").forward(r,s);
    }
}
