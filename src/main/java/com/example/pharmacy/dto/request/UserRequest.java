package com.example.pharmacy.dto.request;

import com.example.pharmacy.model.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRequest {

    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name must be at most 100 characters")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    @Size(max = 150, message = "Email must be at most 150 characters")
    private String email;

    // Adjust the regex if you need country-specific formats
    @NotBlank(message = "Phone is required")
    @Pattern(regexp = "^[0-9+\\-() ]{7,20}$",
            message = "Phone must contain 7-20 digits/symbols (0-9, +, -, (), space)")
    private String phone;

    @NotNull(message = "Role is required")
    private Role role;

    public @NotBlank(message = "Name is required") @Size(max = 100, message = "Name must be at most 100 characters") String getName() {
        return name;
    }

    public void setName(@NotBlank(message = "Name is required") @Size(max = 100, message = "Name must be at most 100 characters") String name) {
        this.name = name;
    }

    public @NotBlank(message = "Email is required") @Email(message = "Email must be valid") @Size(max = 150, message = "Email must be at most 150 characters") String getEmail() {
        return email;
    }

    public void setEmail(@NotBlank(message = "Email is required") @Email(message = "Email must be valid") @Size(max = 150, message = "Email must be at most 150 characters") String email) {
        this.email = email;
    }

    public @NotBlank(message = "Phone is required") @Pattern(regexp = "^[0-9+\\-() ]{7,20}$",
            message = "Phone must contain 7-20 digits/symbols (0-9, +, -, (), space)") String getPhone() {
        return phone;
    }

    public void setPhone(@NotBlank(message = "Phone is required") @Pattern(regexp = "^[0-9+\\-() ]{7,20}$",
            message = "Phone must contain 7-20 digits/symbols (0-9, +, -, (), space)") String phone) {
        this.phone = phone;
    }

    public @NotNull(message = "Role is required") Role getRole() {
        return role;
    }

    public void setRole(@NotNull(message = "Role is required") Role role) {
        this.role = role;
    }

    // (Optional) Keep getters/setters only if you need them explicitly.
    // Lombok @Data already generates them.
}