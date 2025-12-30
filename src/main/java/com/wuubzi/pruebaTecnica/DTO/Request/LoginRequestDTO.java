package com.wuubzi.pruebaTecnica.DTO.Request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class LoginRequestDTO {
    @NotNull
    @Email
    private String gmail;
    @NotNull
    private String password;
}
