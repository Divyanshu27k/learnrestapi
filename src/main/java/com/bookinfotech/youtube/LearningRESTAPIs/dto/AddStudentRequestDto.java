package com.bookinfotech.youtube.LearningRESTAPIs.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jdk.jfr.Name;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data //if this Annotaion auto create constructor and getter and setter

public class AddStudentRequestDto {

        @NotBlank(message = "Name is requerd")
        @Size(min =3 , max = 30,message = "Name Should be of length 3 to 30 Characters")
        private String name;
        @Email
        @NotBlank(message = "Email is Required")
        private String email;
        private String mobileno;
        private String address;
}
