package com.example.KTRAGIUAKI_2280601812.service;

import com.example.KTRAGIUAKI_2280601812.entity.Student;
import com.example.KTRAGIUAKI_2280601812.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final StudentRepository studentRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Người dùng không tìm thấy: " + username));

        return createUserDetails(student);
    }

    public UserDetails loadUserById(Long id) throws UsernameNotFoundException {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new UsernameNotFoundException("Người dùng không tìm thấy với ID: " + id));

        return createUserDetails(student);
    }

    private UserDetails createUserDetails(Student student) {
        Collection<GrantedAuthority> authorities = student.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role.getName()))
                .collect(java.util.stream.Collectors.toList());

        return User.builder()
                .username(student.getUsername())
                .password(student.getPassword())
                .authorities(authorities)
                .accountExpired(false)
                .accountLocked(false)
                .credentialsExpired(false)
                .disabled(false)
                .build();
    }
}
