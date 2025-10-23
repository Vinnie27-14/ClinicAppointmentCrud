package com.codegnan.model;

public class Appointment {
    private int appointmentId;
    private String patientName;
    private String doctorName;
    private String date;
    private String time;

    public Appointment(int appointmentId, String patientName, String doctorName, String date, String time) {
        this.appointmentId = appointmentId;
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.date = date;
        this.time = time;
    }

    public int getAppointmentId() { return appointmentId; }
    public void setAppointmentId(int appointmentId) { this.appointmentId = appointmentId; }

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }

    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    @Override
    public String toString() {
        return "Appointment [ID=" + appointmentId + ", Patient=" + patientName + 
               ", Doctor=" + doctorName + ", Date=" + date + ", Time=" + time + "]";
    }
}