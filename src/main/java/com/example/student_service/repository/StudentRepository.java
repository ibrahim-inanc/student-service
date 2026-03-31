package com.example.student_service.repository;

import com.example.student_service.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<StudentEntity,Long> {

    List<StudentEntity> findByName(String name);
    List<StudentEntity> findBySurname(String surname);
    List<StudentEntity> findByNameAndSurname(String name, String surname);

}
