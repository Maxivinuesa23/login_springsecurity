package primerLogin.demo_jwt.User;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<Usuario, Integer> {
     Optional<Usuario> findByUsername(String username);
}
