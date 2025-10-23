package com.codegnan.service;

import java.util.List;
import com.codegnan.dao.AppointmentDao;
import com.codegnan.dao.AppointmentDaoImpl;
import com.codegnan.model.Appointment;
import com.codegnan.exceptions.AppointmentNotFoundException;

public class AppointmentServiceImpl implements AppointmentService {
    private AppointmentDao dao = new AppointmentDaoImpl();

    @Override
    public void addAppointment(Appointment appointment) {
        dao.addAppointment(appointment);
    }

    @Override
    public List<Appointment> findAllAppointments() {
        return dao.findAllAppointments();
    }

    @Override
    public Appointment findById(int id) throws AppointmentNotFoundException {
        return dao.findById(id);
    }

    @Override
    public void updateAppointment(Appointment appointment) throws AppointmentNotFoundException {
        dao.updateAppointment(appointment);
    }

    @Override
    public void deleteAppointment(int id) throws AppointmentNotFoundException {
        dao.deleteAppointment(id);
    }
}