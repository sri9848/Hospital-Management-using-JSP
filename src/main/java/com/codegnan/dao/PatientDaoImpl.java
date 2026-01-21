package com.codegnan.dao;

import java.sql.*;
import java.util.*;
import com.codegnan.factories.ConnectionFactory;
import com.codegnan.model.Patient;

public class PatientDaoImpl implements PatientDao {

    public List<Patient> findAll() {
        List<Patient> list = new ArrayList<>();
        String sql = "SELECT * FROM patients";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Patient(
                    rs.getInt("patient_id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("gender"),
                    rs.getString("disease"),
                    rs.getInt("doctor_id")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public Patient findById(int id) {
        Patient p = null;
        String sql = "SELECT * FROM patients WHERE patient_id=?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                p = new Patient(
                    rs.getInt("patient_id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("gender"),
                    rs.getString("disease"),
                    rs.getInt("doctor_id")
                );
            }
        } catch (Exception e) { e.printStackTrace(); }
        return p;
    }

    public void save(Patient p) {
        String sql =
          "INSERT INTO patients(name,age,gender,disease,doctor_id) VALUES(?,?,?,?,?)";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getName());
            ps.setInt(2, p.getAge());
            ps.setString(3, p.getGender());
            ps.setString(4, p.getDisease());
            ps.setInt(5, p.getDoctorId());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void update(Patient p) {
        String sql =
          "UPDATE patients SET name=?,age=?,gender=?,disease=?,doctor_id=? WHERE patient_id=?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getName());
            ps.setInt(2, p.getAge());
            ps.setString(3, p.getGender());
            ps.setString(4, p.getDisease());
            ps.setInt(5, p.getDoctorId());
            ps.setInt(6, p.getPatientId());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void delete(int id) {
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps =
                con.prepareStatement("DELETE FROM patients WHERE patient_id=?")) {

            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }
}
