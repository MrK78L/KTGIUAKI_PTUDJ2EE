package com.example.KTRAGIUAKI_2280601812.repository;

import com.example.KTRAGIUAKI_2280601812.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByUsername(String username);
    Optional<Student> findByEmail(String email);
    Optional<Student> findByOauth2Id(String oauth2Id);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}
