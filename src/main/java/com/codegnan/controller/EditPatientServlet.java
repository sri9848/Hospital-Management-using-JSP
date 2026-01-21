package com.codegnan.controller;

import java.io.IOException;

import com.codegnan.model.Patient;
import com.codegnan.service.PatientService;
import com.codegnan.service.PatientServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/edit-patient")
public class EditPatientServlet extends HttpServlet {

    private PatientService service = new PatientServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        req.setAttribute("patient", service.getPatient(id));
        req.getRequestDispatcher("/edit-patient.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        Patient p = new Patient(
            Integer.parseInt(req.getParameter("id")),
            req.getParameter("name"),
            Integer.parseInt(req.getParameter("age")),
            req.getParameter("gender"),
            req.getParameter("disease"),
            Integer.parseInt(req.getParameter("doctorId"))
        );

        service.updatePatient(p);
        resp.sendRedirect(req.getContextPath() + "/admin/patients");
    }
}
