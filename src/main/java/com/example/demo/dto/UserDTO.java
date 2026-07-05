package com.example.demo.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {

    @NotBlank(message = "The username can't be blank")
    @Size(message = "The length must be between 6 and 30 characters.", min = 6, max = 30)
    private String username;

    @NotBlank(message = "The password can't be blank")
    @Pattern(message = "Your password must have at least one upper character, one special character and at least 8 characters in length.", regexp = "^(?=.*[A-Z])(?=.*[@#$%^&*]).{8,}$")
    private String password;

    @NotBlank(message = "The email can't be blank")
    @Email(message = "Your email is not valid.")
    private String email;

    @NotBlank(message = "The gender can't be blank")
    @Pattern(message = "Your gender is not valid.", regexp = "(MALE|FEMALE|OTHER)")
    private String gender;

    @NotNull(message = "The date of birth can't be blank")
    @Past(message = "The date of birth must be in the past")
    private LocalDate dateOfBirth;

}