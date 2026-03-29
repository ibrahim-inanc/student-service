package com.example.student_service.controller;

import com.example.student_service.entity.StudentEntity;
import com.example.student_service.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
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
    public List<StudentEntity> getAllStudents(){
        return studentService.getAllStudents();
    }

    @GetMapping("/search")
    public List<StudentEntity> searchStudent(@RequestParam String name){
        return studentService.searchByName(name);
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
