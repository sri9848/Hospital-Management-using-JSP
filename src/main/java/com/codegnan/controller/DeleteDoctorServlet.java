package com.codegnan.controller;

import java.io.IOException;

import com.codegnan.service.DoctorService;
import com.codegnan.service.DoctorServiceImpl;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/admin/delete-doctor")
public class DeleteDoctorServlet extends HttpServlet {

    private DoctorService service = new DoctorServiceImpl();

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        service.delete(Integer.parseInt(req.getParameter("id")));
        res.sendRedirect("doctors");
    }
}
