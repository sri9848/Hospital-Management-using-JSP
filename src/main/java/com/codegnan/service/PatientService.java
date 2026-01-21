package com.codegnan.service;

import java.util.List;
import com.codegnan.model.Patient;

public interface PatientService {
    List<Patient> getAllPatients();
    Patient getPatient(int id);
    void addPatient(Patient p);
    void updatePatient(Patient p);
    void deletePatient(int id);
}
