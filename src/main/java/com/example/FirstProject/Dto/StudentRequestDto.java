package com.example.FirstProject.Dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import org.springframework.stereotype.Component;

@Component
@Data
public class StudentRequestDto {
    @NotNull(message = "Name must be required")
    @Size(min = 3, max = 10, message = "Name must be in range")
    private String name;
    @Max(150)
    @Min(100)
    private Integer RollNo;
    @NotNull(message = "division must be required")
    @Size(min = 1, max = 1)
    private String div;
}
