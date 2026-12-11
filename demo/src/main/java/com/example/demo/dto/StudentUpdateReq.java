package com.example.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;

public record StudentUpdateReq(

        @Pattern(regexp = ".*\\S.*", message = "Name must not be blank")
        String name,

        @Email(message = "Invalid email format")
        String email,

        @Min(value = 5, message = "Age must be at least 5")
        @Max(value = 100, message = "Age must be at most 100")
        Integer age

) {}
