package com.java.datatransferobjectdtos.service;

import com.java.datatransferobjectdtos.dto.StudentRequestDto;
import com.java.datatransferobjectdtos.dto.StudentResponseDto;
import com.java.datatransferobjectdtos.entity.Student;
import com.java.datatransferobjectdtos.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    // here i will use the Dtos to send receive the Data from the entity to database

    //adding new List of Student
   public StudentResponseDto addingStudents(StudentRequestDto requestDtos){
          //her i have to map Dto with Entity
       Student addStudent=new Student();
       addStudent.setStudentName(requestDtos.getName());
       addStudent.setEmail(requestDtos.getEmail());
       addStudent.setRegistrationCode("REG"+System.currentTimeMillis());
       addStudent.setPassword(requestDtos.getPassword());

       //now save the student
       Student saveStudent =studentRepository.save(addStudent);

       //now i need to format response this prevent Api block
       StudentResponseDto responseDto =new StudentResponseDto();
        responseDto.setEmail(addStudent.getEmail());
        responseDto.setName(addStudent.getStudentName());

       return responseDto;
    }



}
