package com.learnwithalex.jwt_security.dto;

import com.learnwithalex.jwt_security.model.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegisterRequest {
    @NotBlank(message = "Full name is required")
    @Size(min = 3,max = 50, message = "Full name must be between 3 and 50 characters long.")
    private String fullName;

    @NotBlank(message = "Username is required")
    @Size(min = 5,max = 50, message = "username must be between 5 and 10 characters long.")
    private String username;

    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 15, message = "Password must be between 8 and 15 characters")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&.])[A-Za-z\\d@$!%*?&.]{8,15}$",
            message = "Password must be 8–15 characters and include at least one uppercase letter, one lowercase letter, one number, and one special character."
    )
    private String password;


    private Role role;

}
