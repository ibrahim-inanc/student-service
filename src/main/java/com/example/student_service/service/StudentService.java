package com.example.student_service.service;

import com.example.student_service.dto.StudentDto;
import com.example.student_service.entity.StudentEntity;
import com.example.student_service.mapper.StudentMapper;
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
    public List<StudentDto> getAllStudents() {
        List<StudentEntity> students = studentRepository.findAll();
        log.info("Tüm öğrenciler getiriliyor");  // Bu satır loglamayı yapar
        return students.stream().map(StudentMapper::toDto)
                .toList();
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


    public List<StudentEntity> searchStudentsByNamePrefix(String namePrefix) {
        log.info("Öğrenciler isim ön ekiyle aranıyor: {}", namePrefix);
        return studentRepository.findByNameStartingWith(namePrefix);
    }
    // Silme İşlemi
    public void deleteStudent(long id) {
        studentRepository.deleteById(id);
    }
}
