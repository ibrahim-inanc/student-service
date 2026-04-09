package com.example.student_service.mapper;

import com.example.student_service.dto.StudentDto;
import com.example.student_service.entity.StudentEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
public class StudentMapper {
    public static StudentDto toDto(StudentEntity studentEntity) {
        StudentDto dto = new StudentDto();
        dto.setName(studentEntity.getName());
        dto.setSurname(studentEntity.getSurname());
        dto.setDepartment(studentEntity.getDepartment());
        return dto;
    }
}