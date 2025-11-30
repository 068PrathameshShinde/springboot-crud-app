package com.example.FirstProject.Service;

import com.example.FirstProject.Dto.StudentRequestDto;
import com.example.FirstProject.Dto.StudentResponseDto;
import com.example.FirstProject.Entities.Student;
import com.example.FirstProject.Exception.StudentNotFoundException;
import com.example.FirstProject.Repo.StudentRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService implements IStudentService{
    @Autowired
    private StudentRepo repo;
    @Autowired
    private ModelMapper mapper;

    public ResponseEntity<StudentResponseDto> addStudent(StudentRequestDto requestDto){
        Student student=this.convertDtoToEntity(requestDto);
        return new ResponseEntity<>(this.convertEntityToDto(repo.save(student)), HttpStatus.CREATED);
    }

    public ResponseEntity<List<StudentResponseDto>> getAllStudent(){
        return new ResponseEntity<>( repo.findAll().stream().map(e->this.convertEntityToDto(e)).toList(), HttpStatus.OK);
    }

    public ResponseEntity<StudentResponseDto> getStudentById(Integer id){
        if(repo.existsById(id)){
            return new ResponseEntity<>(convertEntityToDto(repo.findById(id).get()), HttpStatus.OK);
        }else {
            throw new StudentNotFoundException("Student Not Found!!! Please check the Id and Please try again later.");
        }

    }

    public ResponseEntity<String> deteleStudentById(Integer id){
        if(repo.existsById(id)){
            repo.deleteById(id);
            return new ResponseEntity<>("Student deleted successfully!!", HttpStatus.OK);
        }
        return new ResponseEntity<>("Student not found. Please check student Id and try again later.", HttpStatus.OK);
    }

    public ResponseEntity<StudentResponseDto> updateStudent(StudentRequestDto requestDto){
        return  new ResponseEntity<>( convertEntityToDto( repo.save( convertDtoToEntity(requestDto))), HttpStatus.CREATED);
    }

    public Student convertDtoToEntity(StudentRequestDto requestDto){
        return mapper.map(requestDto, Student.class);
    }

    public StudentResponseDto convertEntityToDto(Student student){
        return mapper.map(student, StudentResponseDto.class);
    }
}

