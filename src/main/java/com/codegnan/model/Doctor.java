package com.codegnan.model;

public class Doctor {
    private int doctorId;
    private String name;
    private String specialization;

    public Doctor() {}

    public Doctor(int id, String name, String spec) {
        this.doctorId = id;
        this.name = name;
        this.specialization = spec;
    }

    public int getDoctorId() { return doctorId; }
    public void setDoctorId(int doctorId) { this.doctorId = doctorId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
}
