package com.nikhilpractice.LearningRestAPIs.repository;


import com.nikhilpractice.LearningRestAPIs.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
//jpa repository has methods like create,update,delete...
public interface StudentRepository extends JpaRepository<Student, Long> {

}
