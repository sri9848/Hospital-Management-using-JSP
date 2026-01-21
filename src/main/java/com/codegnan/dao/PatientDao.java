package com.codegnan.dao;

import java.util.List;
import com.codegnan.model.Patient;

public interface PatientDao {
    List<Patient> findAll();
    Patient findById(int id);
    void save(Patient p);
    void update(Patient p);
    void delete(int id);
}
