package com.example.KTRAGIUAKI_2280601812.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentDTO {
    private Long id;
    private String username;
    private String email;
    private String fullName;
}
