package com.codegnan.dao;

import java.util.List;
import com.codegnan.model.Doctor;

public interface DoctorDao {
    List<Doctor> findAll();
    Doctor findById(int id);
    void save(Doctor d);
    void update(Doctor d);
    void delete(int id);
}
