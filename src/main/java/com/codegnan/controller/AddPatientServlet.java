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
@WebServlet("/admin/add-patient")
public class AddPatientServlet extends HttpServlet {

    private PatientService service = new PatientServiceImpl();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/add-patient.jsp").forward(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        Patient p = new Patient();
        p.setName(req.getParameter("name"));
        p.setAge(Integer.parseInt(req.getParameter("age")));
        p.setGender(req.getParameter("gender"));
        p.setDisease(req.getParameter("disease"));

        String docIdStr = req.getParameter("doctorId");
        p.setDoctorId(
            (docIdStr != null && !docIdStr.isEmpty())
            ? Integer.parseInt(docIdStr) : 0
        );

        service.addPatient(p);
        resp.sendRedirect(req.getContextPath() + "/admin/patients");
    }
}
