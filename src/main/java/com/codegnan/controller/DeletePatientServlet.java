package com.codegnan.controller;

import java.io.IOException;

import com.codegnan.service.PatientService;
import com.codegnan.service.PatientServiceImpl;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/delete-patient")
public class DeletePatientServlet extends HttpServlet {

    private PatientService service = new PatientServiceImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        service.deletePatient(id);

        resp.sendRedirect(req.getContextPath() + "/admin/patients");
    }
}
