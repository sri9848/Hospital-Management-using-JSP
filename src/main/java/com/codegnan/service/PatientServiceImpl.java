package com.codegnan.service;

import java.util.List;
import com.codegnan.dao.*;
import com.codegnan.model.Patient;

public class PatientServiceImpl implements PatientService {

    private PatientDao dao = new PatientDaoImpl();

    public List<Patient> getAllPatients() {
        return dao.findAll();
    }

    public Patient getPatient(int id) {
        return dao.findById(id);
    }

    public void addPatient(Patient p) {
        dao.save(p);
    }

    public void updatePatient(Patient p) {
        dao.update(p);
    }

    public void deletePatient(int id) {
        dao.delete(id);
    }
}
