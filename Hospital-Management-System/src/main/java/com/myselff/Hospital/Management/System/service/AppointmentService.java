package com.myselff.Hospital.Management.System.service;

import com.myselff.Hospital.Management.System.docLoginModels.Appointment;
import com.myselff.Hospital.Management.System.repository.AppointmentsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.List;

@Service
public class AppointmentService implements AppointmentServiceInterface{


    private AppointmentsRepository appointmentsRepository;

    @Autowired
    public AppointmentService(AppointmentsRepository appointmentsRepository) {
        this.appointmentsRepository = appointmentsRepository;
    }

    @Override
    public Appointment createAppointment(Appointment appointment) {
        return appointmentsRepository.save(appointment);
    }

    @Override
    public List<Appointment> getAllAppointment() {
        return appointmentsRepository.findAll();
    }

    @Override
    public Boolean deleteAppointment(Long id) {
        Appointment findAppointmentByiD = appointmentsRepository.findById(id).orElse(null);

        if(!ObjectUtils.isEmpty(findAppointmentByiD)){
            appointmentsRepository.delete(findAppointmentByiD);
            return true;
        }else{
            return false;
        }
    }
}
