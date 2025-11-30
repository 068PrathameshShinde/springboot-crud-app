package com.example.FirstProject.Dto;

import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class StudentResponseDto {
    private Integer id;
    private String name;
    private Integer RollNo;
}
