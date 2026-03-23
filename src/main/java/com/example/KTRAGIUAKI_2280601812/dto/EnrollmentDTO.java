package com.example.KTRAGIUAKI_2280601812.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EnrollmentDTO {
    private Long id;
    private Long studentId;
    private String studentUsername;
    private Long courseId;
    private String courseName;
    private LocalDateTime enrollDate;
    private String grade;
    private String status;
}
