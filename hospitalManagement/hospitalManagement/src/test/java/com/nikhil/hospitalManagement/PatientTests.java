package com.nikhil.hospitalManagement;

import com.nikhil.hospitalManagement.entity.Patient;
import com.nikhil.hospitalManagement.repository.PatientRepository;
import com.nikhil.hospitalManagement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
public class PatientTests {

    @Autowired
    private PatientRepository patientRepository;

    @Test
    public void testPatientRepository(){

//        List<Patient> patientList=patientRepository.findAll();
        List<Patient> patientList=patientRepository.findAllPatientWithAppointment();
        System.out.println(patientList);
    }

    @Autowired
    private PatientService patientService;

    @Test
    public void testTransactionMethods(){
//        Patient patient = patientService.getPatientById(1L);
//        System.out.println(patient);

//        Patient patient=patientRepository.findByName("nikhil");
//        System.out.println(patient);
//
//        List<Patient> patient1=patientRepository.findByBirthDateOrEmail(LocalDate.of(2002,12,03),String.valueOf("akki@gmail.com"));
//        System.out.println(patient1);

//                List<Patient> patient1=patientRepository.findByNameContaining("ni");
//                System.out.println(patient1);

//          List<Patient> p=patientRepository.findByBornAfterDate(LocalDate.of(1999,12,03));
//          for(Patient it:p){
//              System.out.println(it);
//          }

//        List<Object[]> p=patientRepository.CountHowManyMales();
//        for(Object[] objects:p){
//            System.out.println(objects[0]+" "+objects[1]);
//        }
//
//        Page<Patient> p1=patientRepository.findAllPatients(PageRequest.of(1,2));
//        for(Patient it:p1){
//              System.out.println(it);
//        }
//
//        int rowsUpdated=patientRepository.updateNameWithId("nikhil",1L);
//        System.out.println(rowsUpdated);
    }

}
