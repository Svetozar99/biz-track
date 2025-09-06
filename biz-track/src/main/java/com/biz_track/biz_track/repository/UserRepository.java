package com.biz_track.biz_track.repository;

import com.biz_track.biz_track.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    @Query(value = "SELECT * FROM USERS WHERE (username = :username OR email = :username)",  nativeQuery = true)
    Optional<User> findByUsernameOrEmail(@Param("username") String username);
    @Query(value = "SELECT * FROM USERS WHERE Id = :id", nativeQuery = true)
    Optional<User> findActiveById(@Param("id") Long id);

    @Query(value = "SELECT COUNT(*) > 0 FROM USERS WHERE username = :username", nativeQuery = true)
    Integer existsByUsername(@Param("username") String username);

    @Query(value = "SELECT COUNT(*) FROM USERS WHERE email = :email", nativeQuery = true)
    Integer existsByEmail(@Param("email") String email);

    @Query(value = "SELECT * FROM USERS WHERE username IN (:usernames)", nativeQuery = true)
    List<User> findAllByUsernames(@Param("usernames") List<String> usernames);
}
