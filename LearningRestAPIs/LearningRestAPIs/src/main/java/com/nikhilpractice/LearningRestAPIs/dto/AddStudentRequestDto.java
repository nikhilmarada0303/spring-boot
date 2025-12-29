package com.nikhilpractice.LearningRestAPIs.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data  // all these getters and setters are in this annotation

public class AddStudentRequestDto {
    @NotBlank(message = "Name is required")
    @Size(min=3,max=30,message="Name should be of length 3 to 30 characters")
    private String name;

    @Email
    @NotBlank(message = "Email is required")
    private String email;
}
