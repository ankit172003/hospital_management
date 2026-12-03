package com.codingshuttle.hospitalManagementSystem;

import com.codingshuttle.hospitalManagementSystem.Service.AppointmentService;
import com.codingshuttle.hospitalManagementSystem.Service.InsuranceService;
import com.codingshuttle.hospitalManagementSystem.Service.PatientService;
import com.codingshuttle.hospitalManagementSystem.entity.Appointment;
import com.codingshuttle.hospitalManagementSystem.entity.Insurance;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTest {

    @Autowired
    private InsuranceService insuranceService;

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private PatientService patientService;

    @Test
    public void testAssignInsuranceToPatient(){

        Insurance insurance = Insurance.builder()
                .provider("HDFC")
                .policyNumber("HDFC123")
                .validUntil(LocalDate.of(2030,04,17))
                .build();

        var updateInsurance = insuranceService.assignInsuranceToPatient(insurance,1L);

        System.out.println(updateInsurance);

//        patientService.deletePatient(1L);

        var patient = insuranceService.removeInsuranceOfPatient(1L);
        System.out.println(patient);
    }


    @Test
    public void testCreateAppointment(){
        Appointment appointment = Appointment.builder()
                .appointmentTime(LocalDateTime.of(2026,11,30,3,4,4))
                .reason("cough")
                .build();

        var updatedAppointment = appointmentService.createNewAppointment(appointment,1L,2L);
        System.out.println(updatedAppointment);

        patientService.deletePatient(1L);
    }
}
