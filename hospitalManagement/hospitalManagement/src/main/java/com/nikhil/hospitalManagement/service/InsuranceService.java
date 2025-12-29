package com.nikhil.hospitalManagement.service;


import com.nikhil.hospitalManagement.entity.Insurance;
import com.nikhil.hospitalManagement.entity.Patient;
import com.nikhil.hospitalManagement.repository.InsuranceRepository;
import com.nikhil.hospitalManagement.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.hibernate.action.internal.EntityActionVetoException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class InsuranceService {
    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance,Long patientId){
        Patient patient=patientRepository.findById(patientId)
                .orElseThrow(()->new EntityNotFoundException("Patient not found with id: "+patientId));

        patient.setInsurance(insurance);
        insurance.setPatient(patient);      //bi directional consistency maintainence

        return patient;
    }

    @Transactional
    public Patient disaccociateInsuranceFromPatient(Long patientId){
        Patient patient=patientRepository.findById(patientId)
                .orElseThrow(()-> new EntityNotFoundException("patient not found with id: "+patientId));

        patient.setInsurance(null);
        return patient;
    }

}
