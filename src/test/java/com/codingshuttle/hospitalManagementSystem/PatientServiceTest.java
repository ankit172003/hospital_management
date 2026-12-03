package com.codingshuttle.hospitalManagementSystem;

import com.codingshuttle.hospitalManagementSystem.Repostiory.PatientRepository;
import com.codingshuttle.hospitalManagementSystem.Service.PatientService;
import com.codingshuttle.hospitalManagementSystem.dto.BloodGroupStats;
import com.codingshuttle.hospitalManagementSystem.dto.CPatientInfo;
import com.codingshuttle.hospitalManagementSystem.dto.IPatientInfo;
import com.codingshuttle.hospitalManagementSystem.entity.Patient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PatientServiceTest {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    PatientService patientService;

    @Test
    void testPatient(){
        //List<Patient> patients = patientRepository.findAll();
        //List<CPatientInfo> patients = patientRepository.getAllPatientInfoConcrete();
//        List<BloodGroupStats> patients = patientRepository.getBloodGroupStats();
//        for (var p : patients) {
//            System.out.println(p);
//        }

//        int rowsAffected = patientRepository.updatePatientNameWithId("Anuj", 1L);
//        System.out.println(rowsAffected);

//        patientService.testPatientTransactional();\


        List<Patient> patientList = patientRepository.getAllPatientWithAppointments();
        for(var p: patientList){
            System.out.println(p);
        }
    }

}
