package com.codingshuttle.hospitalManagementSystem.Service;

import com.codingshuttle.hospitalManagementSystem.Repostiory.PatientRepository;
import com.codingshuttle.hospitalManagementSystem.entity.Patient;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    @Transactional
    public void testPatientTransactional(){

        Patient p1 = patientRepository.findById(1L).orElseThrow();
        Patient p2 = patientRepository.findById(1L).orElseThrow();

        System.out.println(p1 +" "+p2);
        System.out.println(p1 == p2);

        p1.setName("Random Name");

    }

    @Transactional
    public void deletePatient(Long patientId){
        patientRepository.findById(patientId).orElseThrow();
        patientRepository.deleteById(patientId);
    }
}
