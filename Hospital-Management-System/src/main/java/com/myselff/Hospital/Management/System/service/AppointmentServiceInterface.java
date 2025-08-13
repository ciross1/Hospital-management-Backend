package com.myselff.Hospital.Management.System.service;

import com.myselff.Hospital.Management.System.docLoginModels.Appointment;

import java.util.List;

public interface AppointmentServiceInterface {

    public Appointment createAppointment(Appointment appointment);
    public List<Appointment> getAllAppointment();
    public Boolean deleteAppointment(Long id);

}
