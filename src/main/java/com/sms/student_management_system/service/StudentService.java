package com.sms.student_management_system.service;

import com.sms.student_management_system.dto.StudentDto;
import com.sms.student_management_system.entity.Student;
import jakarta.validation.Valid;

import java.util.List;

public interface StudentService {
    List<StudentDto> getAllStudents();

    void createStudent(StudentDto student);

    StudentDto getStudentById(Long studentId);

    void updateStudent(@Valid StudentDto studentDto);

    void deleteStudent(Long studentId);
}
