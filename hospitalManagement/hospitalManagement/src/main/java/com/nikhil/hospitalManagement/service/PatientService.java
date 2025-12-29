package com.nikhil.hospitalManagement.service;

import com.nikhil.hospitalManagement.entity.Patient;
import com.nikhil.hospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    @Transactional
    public Patient getPatientById(Long id){

        Patient p1=patientRepository.findById(id).orElseThrow();

        Patient p2=patientRepository.findById(id).orElseThrow();

        p1.setName("yoyo");

        return p1;

    }
}
