package com.codingshuttle.hospitalManagementSystem.Service;

import com.codingshuttle.hospitalManagementSystem.Repostiory.InsuranceRepository;
import com.codingshuttle.hospitalManagementSystem.Repostiory.PatientRepository;
import com.codingshuttle.hospitalManagementSystem.entity.Insurance;
import com.codingshuttle.hospitalManagementSystem.entity.Patient;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {

    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Insurance assignInsuranceToPatient(Insurance insurance, Long patientId){

        Patient patient = patientRepository.findById(patientId).orElseThrow();

        patient.setInsurance(insurance); //dirty's patient

        insurance.setPatient(patient); //optional

        return insurance;

    }



    @Transactional
    public Insurance updateInsuranceOfPatient(Insurance insurance, Long patientId){
        Patient patient = patientRepository.findById(patientId).orElseThrow();

        patient.setInsurance(insurance); //dirty's patient

        insurance.setPatient(patient); //optional

        return insurance;
    }

    @Transactional
    public Patient removeInsuranceOfPatient(Long patientId){
        Patient patient = patientRepository.findById(patientId).orElseThrow();

        patient.setInsurance(null); //dirty patient

        return patient;
    }


}
