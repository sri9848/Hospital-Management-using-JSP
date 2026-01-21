package com.codegnan.service;

import java.util.List;
import com.codegnan.model.Doctor;

public interface DoctorService {
    List<Doctor> getAll();
    Doctor get(int id);
    void add(Doctor d);
    void update(Doctor d);
    void delete(int id);
}
