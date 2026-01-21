package com.codegnan.controller;

import java.io.IOException;

import com.codegnan.service.PatientService;
import com.codegnan.service.PatientServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/admin/patients")
public class ViewPatientsServlet extends HttpServlet {

    private PatientService service = new PatientServiceImpl();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setAttribute("patients", service.getAllPatients());
        req.getRequestDispatcher("/admin-patients.jsp")
           .forward(req, resp);
    }
}
