package com.example.KTRAGIUAKI_2280601812.service;

import com.example.KTRAGIUAKI_2280601812.dto.RegisterRequest;
import com.example.KTRAGIUAKI_2280601812.dto.StudentDTO;
import com.example.KTRAGIUAKI_2280601812.entity.Role;
import com.example.KTRAGIUAKI_2280601812.entity.Student;
import com.example.KTRAGIUAKI_2280601812.repository.RoleRepository;
import com.example.KTRAGIUAKI_2280601812.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class StudentService {
    private final StudentRepository studentRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public Student registerStudent(RegisterRequest request) throws Exception {
        if (studentRepository.existsByUsername(request.getUsername())) {
            throw new Exception("Username đã tồn tại");
        }
        if (studentRepository.existsByEmail(request.getEmail())) {
            throw new Exception("Email đã tồn tại");
        }

        Student student = new Student();
        student.setUsername(request.getUsername());
        student.setPassword(passwordEncoder.encode(request.getPassword()));
        student.setEmail(request.getEmail());
        student.setFullName(request.getFullName());

        // Assign default STUDENT role
        Role studentRole = roleRepository.findByName("STUDENT")
                .orElseGet(() -> roleRepository.save(new Role("STUDENT")));
        student.addRole(studentRole);

        return studentRepository.save(student);
    }

    public Optional<Student> findByUsername(String username) {
        return studentRepository.findByUsername(username);
    }

    public Optional<Student> findByEmail(String email) {
        return studentRepository.findByEmail(email);
    }

    public Optional<Student> findById(Long id) {
        return studentRepository.findById(id);
    }

    public Optional<Student> findByOauth2Id(String oauth2Id) {
        return studentRepository.findByOauth2Id(oauth2Id);
    }

    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    public StudentDTO convertToDTO(Student student) {
        return new StudentDTO(
                student.getId(),
                student.getUsername(),
                student.getEmail(),
                student.getFullName()
        );
    }

    public boolean existsByUsername(String username) {
        return studentRepository.existsByUsername(username);
    }

    public boolean existsByEmail(String email) {
        return studentRepository.existsByEmail(email);
    }

    public Student createOrUpdateOAuth2Student(String oauth2Id, String email, String name, String provider) {
        Optional<Student> existingStudent = studentRepository.findByOauth2Id(oauth2Id);
        if (existingStudent.isPresent()) {
            return existingStudent.get();
        }

        Student student = new Student();
        student.setOauth2Id(oauth2Id);
        student.setOauth2Provider(provider);
        student.setEmail(email);
        student.setFullName(name);
        student.setUsername(oauth2Id); // Use oauth2Id as username initially

        // Assign STUDENT role
        Role studentRole = roleRepository.findByName("STUDENT")
                .orElseGet(() -> roleRepository.save(new Role("STUDENT")));
        student.addRole(studentRole);

        return studentRepository.save(student);
    }
}
