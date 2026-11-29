package ru.ksu.hotel_web.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.ksu.hotel_web.user.entity.UserEntity;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByEmail(String email);

    Optional<UserEntity> findByUsername(String username);
}
