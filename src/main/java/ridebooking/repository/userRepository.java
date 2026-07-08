package ridebooking.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import ridebooking.entity.user;

public interface userRepository extends JpaRepository<user, Long> {

    Optional<user> findByEmail(String email);
    

}