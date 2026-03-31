package com.example.student_service.service;

import com.example.student_service.entity.StudentEntity;
import com.example.student_service.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import java.util.Optional;


@Service
public class StudentService {
    @Autowired
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    private static final Logger log = LoggerFactory.getLogger(StudentService.class);
    // Öğrencileri getir

    public List<StudentEntity> getAllStudents() {
        log.info("Tüm öğrenciler getiriliyor");  // Bu satır loglamayı yapar
        return studentRepository.findAll();
    }

    // Ögrenci kayıt

    public StudentEntity saveStudent(StudentEntity student) {
        return studentRepository.save(student);
    }

    // Mevcut Öğrenci güncelleme

    public StudentEntity updateStudent(long id, StudentEntity studentDetails) {
        StudentEntity existingStudent = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("student not found"));
        existingStudent.setName(studentDetails.getName());
        existingStudent.setDepartment(studentDetails.getDepartment());
        existingStudent.setGender(studentDetails.getGender());
        existingStudent.setPhoneNumber(studentDetails.getPhoneNumber());
        existingStudent.setClassroom(studentDetails.getClassroom());
        return studentRepository.save(existingStudent);

    }

 // isme göre search enpoint
 public List<StudentEntity> searchStudents(Optional<String> name, Optional<String> surname) {
     if (name.isPresent() && surname.isPresent()) {
         return studentRepository.findByNameAndSurname(name.get(), surname.get());
     } else if (name.isPresent()) {
         return studentRepository.findByName(name.get());
     } else if (surname.isPresent()) {
         return studentRepository.findBySurname(surname.get());
     } else {
         return studentRepository.findAll();
     }
 }


    // Silme İşlemi
    public void deleteStudent(long id) {
        studentRepository.deleteById(id);
    }
}
