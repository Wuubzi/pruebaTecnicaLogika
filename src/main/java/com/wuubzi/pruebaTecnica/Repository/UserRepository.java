package com.wuubzi.pruebaTecnica.Repository;

import com.wuubzi.pruebaTecnica.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findUsuariosByGmail(String gmail);
}
