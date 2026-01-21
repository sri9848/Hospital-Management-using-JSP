package com.codegnan.controller;

import java.io.IOException;

import com.codegnan.service.DoctorService;
import com.codegnan.service.DoctorServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/admin/doctors")
public class ViewDoctorsServlet extends HttpServlet {

    private DoctorService service = new DoctorServiceImpl();

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        req.setAttribute("doctors", service.getAll());
        req.getRequestDispatcher("/admin-doctors.jsp").forward(req, res);
    }
}
