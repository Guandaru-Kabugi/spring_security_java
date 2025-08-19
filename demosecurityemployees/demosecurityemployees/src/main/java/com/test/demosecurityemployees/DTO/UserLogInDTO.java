package com.test.demosecurityemployees.DTO;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserLogInDTO {
    @NotBlank(message = "Username Required")
    private String username;
    @NotBlank(message = "Password Required")
    private String password;
}
