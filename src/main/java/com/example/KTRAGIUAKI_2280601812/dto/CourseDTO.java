package com.example.KTRAGIUAKI_2280601812.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CourseDTO {
    private Long id;

    @NotBlank(message = "Tên học phần không được để trống")
    private String name;

    private String description;

    private String image;

    @Positive(message = "Số tín chỉ phải lớn hơn 0")
    private Integer credits;

    @NotBlank(message = "Tên giảng viên không được để trống")
    private String lecturer;

    private Long categoryId;

    private String categoryName;

    private Integer maxStudents;

    private Integer enrolledCount;

    public boolean isAvailable() {
        return enrolledCount < maxStudents;
    }
}
