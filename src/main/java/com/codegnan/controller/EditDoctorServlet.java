package com.codegnan.controller;

import java.io.IOException;

import com.codegnan.model.Doctor;
import com.codegnan.service.DoctorService;
import com.codegnan.service.DoctorServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/admin/edit-doctor")
public class EditDoctorServlet extends HttpServlet {

    private DoctorService service = new DoctorServiceImpl();

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        req.setAttribute("doctor", service.get(id));
        req.getRequestDispatcher("/edit-doctor.jsp").forward(req, res);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        Doctor d = new Doctor(
            Integer.parseInt(req.getParameter("id")),
            req.getParameter("name"),
            req.getParameter("specialization")
        );

        service.update(d);
        res.sendRedirect("doctors");
    }
}
