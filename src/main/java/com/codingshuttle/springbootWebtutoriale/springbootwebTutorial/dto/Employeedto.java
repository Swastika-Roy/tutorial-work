package com.codingshuttle.springbootWebtutoriale.springbootwebTutorial.dto;

import com.codingshuttle.springbootWebtutoriale.springbootwebTutorial.Annotations.employeeValidation;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Employeedto {
    private Long id;

//    @NotNull(message = "Required field in Employee : name")
//    @NotEmpty(message = "Name of the Employee cannot be empty")
    @NotBlank(message = "Name of the Employee cannot be blank")
    @Size(min = 3, max = 10,message = "Name should be in between range [3,10]")
    private String name;

    @NotBlank(message = "Email of the Employee cannot be blank")
    @Email(message = "Email should be valid")
    private String email;


    @NotNull(message = "Age cannot be null")
    @Max(value = 80,message = "age cannot exceed 80")
    @Min(value = 18,message = "age cannot be less than 18")
    private Integer age;


//    @NotNull(message = "Salary cannot be null")
//    @Positive(message = "salary should be positive")
//    //@Digits(integer = 6,fraction = 2,message = "salary should be in form xxxxxx.yy")
//    @DecimalMax(value = "100000.99")
//    @DecimalMin(value = "100.50")
//    private double Salary;


//    @NotBlank(message = "role of the Employee cannot be blank")
////    @Pattern(regexp = "^(ADMIN|USER)$", message = "Role can either be Admin or User")
//    @employeeValidation
//    private String roll;


   @PastOrPresent(message = "date of joining not in future")
    private LocalDate dateOfJoining;

    @AssertTrue(message = "employee should be active")
    @JsonProperty("Isactive")
    private boolean Isactive;
}

