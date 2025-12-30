package com.wuubzi.pruebaTecnica.Utils;

import com.wuubzi.pruebaTecnica.Models.User;
import com.wuubzi.pruebaTecnica.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class CustomUserDetailsService  implements UserDetailsService {
    private final UserRepository userRepository;

    @Autowired
    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String gmail) throws UsernameNotFoundException {
        User user = userRepository.findUsuariosByGmail(gmail)
                .orElseThrow(() ->
                        new UsernameNotFoundException("Usuario no encontrado con el correo: " + gmail)
                );
        return new CustomUserDetails(user);
    }
}
