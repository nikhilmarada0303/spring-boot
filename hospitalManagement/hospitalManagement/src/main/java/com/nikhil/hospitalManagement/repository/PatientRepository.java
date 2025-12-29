package com.nikhil.hospitalManagement.repository;


import com.nikhil.hospitalManagement.entity.Patient;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.web.service.annotation.PatchExchange;

import java.time.LocalDate;
import java.util.List;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    Long Id(Long id);

//    Patient findByName(String name);
//
//    List<Patient> findByBirthDateOrEmail(LocalDate birthDate, String email);
//
//    List<Patient> findByBirthDateBetween(LocalDate a,LocalDate b);
//
//    List<Patient> findByNameContaining(String name);

//    @Query("select p from Patient p where p.birthDate > :birtDate")     //jpql
//    List<Patient> findByBornAfterDate(@Param("birtDate")LocalDate birthDate);
//
//    @Query("select p.gender, Count(p) from Patient p group by p.gender")
//    List<Object[]> CountHowManyMales();

//    @Query(value = "select * from patient", nativeQuery = true)   //hibernate no need to convert to sql from jpql
//    Page<Patient> findAllPatients(Pageable pageable);

//    @Transactional
//    @Modifying
//    @Query("update Patient p set p.name= :name where p.id= :id ")
//    int updateNameWithId(@Param("name") String name,@Param("id") Long id);

    @Query("Select p from Patient p Left Join fetch p.appointments a left join fetch a.doctor")
    List<Patient> findAllPatientWithAppointment();

}

