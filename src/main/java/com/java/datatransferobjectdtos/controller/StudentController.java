package com.java.datatransferobjectdtos.controller;

import com.java.datatransferobjectdtos.dto.StudentRequestDto;
import com.java.datatransferobjectdtos.dto.StudentResponseDto;
import com.java.datatransferobjectdtos.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/student/add")
    public ResponseEntity<StudentResponseDto> saveStudent(@RequestBody StudentRequestDto studentRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.addingStudents(studentRequestDto));
    }

}
