package com.example.FirstProject.Controller;

import com.example.FirstProject.Dto.StudentRequestDto;
import com.example.FirstProject.Dto.StudentResponseDto;
import com.example.FirstProject.Entities.Student;
import com.example.FirstProject.Service.IStudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    private IStudentService service;

    @PostMapping("/student/add")
    public ResponseEntity<StudentResponseDto> addStudent(@RequestBody @Valid StudentRequestDto requestDto){
        return service.addStudent(requestDto);
    }

    @GetMapping("/student/getAll")
    public ResponseEntity<List<StudentResponseDto>> getAllStudents(){
      return service.getAllStudent();
    }

    @GetMapping("/student/getById/{id}")
    public ResponseEntity<StudentResponseDto> getStudentById(@PathVariable Integer id){
        return service.getStudentById(id);
    }

    @DeleteMapping("/student/delete/{id}")
    public ResponseEntity<String> deleteStudentById(@PathVariable Integer id){
        return service.deteleStudentById(id);
    }

    @PutMapping("/student/update")
    public ResponseEntity<StudentResponseDto> updateStudent(@RequestBody StudentRequestDto requestDto){
        return service.updateStudent(requestDto);
    }
}
