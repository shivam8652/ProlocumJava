package in.prolocum.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import in.prolocum.entity.User;

public interface UserRepository
        extends JpaRepository<User, Long> {

    boolean existsByUsername(String username);

    Optional<User> findByUsername(String username);
}