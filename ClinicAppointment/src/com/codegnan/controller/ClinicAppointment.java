package com.codegnan.controller;

import com.codegnan.service.AppointmentServiceImpl;
import com.codegnan.exceptions.AppointmentNotFoundException;
import com.codegnan.model.Appointment;

import java.util.List;

public class ClinicAppointment {
    public static void main(String[] args) throws AppointmentNotFoundException {
        AppointmentServiceImpl service = new AppointmentServiceImpl();

        // Add appointments
        service.addAppointment(new Appointment(1, "John Doe", "Dr. Smith", "2025-10-25", "10:30 AM"));
        service.addAppointment(new Appointment(2, "Jane Roe", "Dr. Adams", "2025-10-26", "02:00 PM"));

        System.out.println("All Appointments:");
        List<Appointment> appointments = service.findAllAppointments();
        for (Appointment appt : appointments) {
            System.out.println(appt);
        }

        System.out.println("\nFind Appointment by ID 1:");
        System.out.println(service.findById(1));

        System.out.println("\nUpdating Appointment 2:");
        Appointment updated = new Appointment(2, "Jane Roe", "Dr. Adams", "2025-10-26", "03:30 PM");
        service.updateAppointment(updated);
        System.out.println("Updated Appointment: " + service.findById(2));

        System.out.println("\nDeleting Appointment 1:");
        service.deleteAppointment(1);

        System.out.println("\nAppointments After Deletion:");
        for (Appointment appt : service.findAllAppointments()) {
            System.out.println(appt);
        }
    }
}