package com.example.student_service.controller;

import com.example.student_service.entity.StudentEntity;
import com.example.student_service.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public List<StudentEntity> getAllStudents(){
        return studentService.getAllStudents();
    }

    @GetMapping("/search")
    public List<StudentEntity> searchStudents(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String surname) {
        return studentService.searchStudents(Optional.ofNullable(name), Optional.ofNullable(surname));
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
