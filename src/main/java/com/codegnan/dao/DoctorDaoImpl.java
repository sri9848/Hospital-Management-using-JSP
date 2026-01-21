package com.codegnan.dao;

import java.sql.*;
import java.util.*;
import com.codegnan.factories.ConnectionFactory;
import com.codegnan.model.Doctor;

public class DoctorDaoImpl implements DoctorDao {

    public List<Doctor> findAll() {
        List<Doctor> list = new ArrayList<>();
        String sql = "SELECT * FROM doctors";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Doctor(
                    rs.getInt("doctor_id"),
                    rs.getString("name"),
                    rs.getString("specialization")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public Doctor findById(int id) {
        Doctor d = null;
        String sql = "SELECT * FROM doctors WHERE doctor_id=?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                d = new Doctor(
                    rs.getInt("doctor_id"),
                    rs.getString("name"),
                    rs.getString("specialization")
                );
            }
        } catch (Exception e) { e.printStackTrace(); }
        return d;
    }

    public void save(Doctor d) {
        String sql = "INSERT INTO doctors(name,specialization) VALUES(?,?)";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, d.getName());
            ps.setString(2, d.getSpecialization());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void update(Doctor d) {
        String sql =
          "UPDATE doctors SET name=?, specialization=? WHERE doctor_id=?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, d.getName());
            ps.setString(2, d.getSpecialization());
            ps.setInt(3, d.getDoctorId());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void delete(int id) {
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps =
                con.prepareStatement("DELETE FROM doctors WHERE doctor_id=?")) {

            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }
}
