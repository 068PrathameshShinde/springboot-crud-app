package com.example.FirstProject.Service;

import com.example.FirstProject.Dto.StudentRequestDto;
import com.example.FirstProject.Dto.StudentResponseDto;
import com.example.FirstProject.Entities.Student;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface IStudentService {
     ResponseEntity<StudentResponseDto> addStudent(StudentRequestDto requestDto);

     ResponseEntity<List<StudentResponseDto>> getAllStudent();

     ResponseEntity<StudentResponseDto> getStudentById(Integer id);

    ResponseEntity<String> deteleStudentById(Integer id);

    ResponseEntity<StudentResponseDto> updateStudent(StudentRequestDto requestDto);
}
