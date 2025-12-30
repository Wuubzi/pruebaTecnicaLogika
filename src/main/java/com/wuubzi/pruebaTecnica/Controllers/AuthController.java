package com.wuubzi.pruebaTecnica.Controllers;

import com.wuubzi.pruebaTecnica.DTO.Request.LoginRequestDTO;
import com.wuubzi.pruebaTecnica.DTO.Response.AuthResponseDTO;
import com.wuubzi.pruebaTecnica.Services.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    @Autowired
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody LoginRequestDTO loginRequestDTO, HttpServletRequest request){
        return new ResponseEntity<>(authService.login(loginRequestDTO, request), HttpStatus.OK);
    }

    @GetMapping("/hash")
    public String register(){
        return authService.hash("admin123");
    }
}
