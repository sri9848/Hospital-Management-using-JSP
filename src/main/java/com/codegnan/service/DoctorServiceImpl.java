package com.codegnan.service;

import java.util.List;
import com.codegnan.dao.*;
import com.codegnan.model.Doctor;

public class DoctorServiceImpl implements DoctorService {

    private DoctorDao dao = new DoctorDaoImpl();

    public List<Doctor> getAll() { return dao.findAll(); }
    public Doctor get(int id) { return dao.findById(id); }
    public void add(Doctor d) { dao.save(d); }
    public void update(Doctor d) { dao.update(d); }
    public void delete(int id) { dao.delete(id); }
}
