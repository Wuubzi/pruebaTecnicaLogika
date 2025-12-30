package com.wuubzi.pruebaTecnica.Services;

import com.wuubzi.pruebaTecnica.DTO.Request.LoginRequestDTO;
import com.wuubzi.pruebaTecnica.DTO.Response.AuthResponseDTO;
import com.wuubzi.pruebaTecnica.DTO.Response.ResponseDTO;
import com.wuubzi.pruebaTecnica.Models.User;
import com.wuubzi.pruebaTecnica.Repository.UserRepository;
import com.wuubzi.pruebaTecnica.Utils.CustomUserDetails;
import com.wuubzi.pruebaTecnica.Utils.DateFormat;
import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final DateFormat dateFormat;

    @Autowired
    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtService jwtService, DateFormat dateFormat) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.dateFormat = dateFormat;
    }

    public AuthResponseDTO login(LoginRequestDTO loginRequestDTO, HttpServletRequest request) {
        Optional<User> userOptional = userRepository.findUsuariosByGmail(loginRequestDTO.getGmail());
        if (userOptional.isEmpty()) {
            throw new EntityNotFoundException("Usuario no encontrado");
        }
        User user = userOptional.get();

        boolean isPasswordMatch =  passwordEncoder.matches(loginRequestDTO.getPassword(), user.getPassword());
        if (!isPasswordMatch) {
            throw new BadCredentialsException("La contraseña es incorrecta");
        }

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequestDTO.getGmail(),
                        loginRequestDTO.getPassword()
                )
        );
        CustomUserDetails userDetails = new CustomUserDetails(user);
        String token = jwtService.generateToken(userDetails);
        return getresponseDTO("Login exitoso", 200, request, token);
    }

    public String hash(String password) {
        return passwordEncoder.encode(password);
    }

    private AuthResponseDTO getresponseDTO(String message, int status, HttpServletRequest request, String token) {
        AuthResponseDTO responseDTO = new AuthResponseDTO();
        responseDTO.setTimestamp(dateFormat.getDate());
        responseDTO.setMessage(message);
        responseDTO.setToken(token);
        responseDTO.setStatus(status);
        responseDTO.setUrl(request.getRequestURI().replace(request.getContextPath(), ""));
        return responseDTO;
    }
}
