package com.example.student_service.controller;

import com.example.student_service.dto.StudentDto;
import com.example.student_service.entity.StudentEntity;
import com.example.student_service.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public List<StudentDto> getAllStudents(){
        return studentService.getAllStudents();
    }

    @GetMapping("/search")
    public List<StudentEntity> searchStudents(@RequestParam String namePrefix) {
        return studentService.searchStudentsByNamePrefix(namePrefix);
    }
    @PostMapping
    public StudentEntity createStudent(@RequestBody StudentEntity studentEntity){
        return studentService.saveStudent(studentEntity);
    }

    @PutMapping("/{id}")
    public StudentEntity updateStudent(@PathVariable    Long id ,  @RequestBody StudentEntity student){
        return studentService.updateStudent(id, student);

    }
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
    }
}
