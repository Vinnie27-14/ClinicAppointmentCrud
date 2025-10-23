
package com.codegnan.dao;

import java.sql.*;
import java.util.*;
import com.codegnan.model.Appointment;
import com.codegnan.exceptions.AppointmentNotFoundException;

public class AppointmentDaoImpl implements AppointmentDao {
    private static final String URL = "jdbc:mysql://localhost:3306/jfs30_32";
    private static final String USER = "root";
    private static final String PASSWORD = "Vinnie@2003";

    private static final String INSERT = "INSERT INTO appointments VALUES (?, ?, ?, ?, ?)";
    private static final String SELECT_ALL = "SELECT * FROM appointments";
    private static final String SELECT_BY_ID = "SELECT * FROM appointments WHERE appointment_id=?";
    private static final String UPDATE = "UPDATE appointments SET patient_name=?, doctor_name=?, date=?, time=? WHERE appointment_id=?";
    private static final String DELETE = "DELETE FROM appointments WHERE appointment_id=?";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    @Override
    public void addAppointment(Appointment appointment) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT)) {
            ps.setInt(1, appointment.getAppointmentId());
            ps.setString(2, appointment.getPatientName());
            ps.setString(3, appointment.getDoctorName());
            ps.setString(4, appointment.getDate());
            ps.setString(5, appointment.getTime());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Appointment> findAllAppointments() {
        List<Appointment> list = new ArrayList<>();
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Appointment(
                        rs.getInt("appointment_id"),
                        rs.getString("patient_name"),
                        rs.getString("doctor_name"),
                        rs.getString("date"),
                        rs.getString("time")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public Appointment findById(int id) throws AppointmentNotFoundException {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_BY_ID)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Appointment(
                        rs.getInt("appointment_id"),
                        rs.getString("patient_name"),
                        rs.getString("doctor_name"),
                        rs.getString("date"),
                        rs.getString("time")
                );
            } else {
                throw new AppointmentNotFoundException("Appointment with ID " + id + " not found");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new AppointmentNotFoundException("Database error");
        }
    }

    @Override
    public void updateAppointment(Appointment appointment) throws AppointmentNotFoundException {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(UPDATE)) {
            ps.setString(1, appointment.getPatientName());
            ps.setString(2, appointment.getDoctorName());
            ps.setString(3, appointment.getDate());
            ps.setString(4, appointment.getTime());
            ps.setInt(5, appointment.getAppointmentId());

            int rows = ps.executeUpdate();
            if (rows == 0) {
                throw new AppointmentNotFoundException("Appointment not found for update");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteAppointment(int id) throws AppointmentNotFoundException {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(DELETE)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows == 0) {
                throw new AppointmentNotFoundException("Appointment not found for deletion");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}