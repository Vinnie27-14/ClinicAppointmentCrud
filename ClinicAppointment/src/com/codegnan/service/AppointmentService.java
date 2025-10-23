package com.codegnan.service;

import java.util.List;
import com.codegnan.model.Appointment;
import com.codegnan.exceptions.AppointmentNotFoundException;

public interface AppointmentService {
    void addAppointment(Appointment appointment);
    List<Appointment> findAllAppointments();
    Appointment findById(int id) throws AppointmentNotFoundException;
    void updateAppointment(Appointment appointment) throws AppointmentNotFoundException;
    void deleteAppointment(int id) throws AppointmentNotFoundException;
}