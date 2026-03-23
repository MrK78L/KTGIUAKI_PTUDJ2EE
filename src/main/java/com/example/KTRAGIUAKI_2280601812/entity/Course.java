package com.example.KTRAGIUAKI_2280601812.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "course")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên học phần không được để trống")
    @Column(name = "name", nullable = false, length = 200)
    private String name;

    @Column(name = "description", columnDefinition = "LONGTEXT")
    private String description;

    @Column(name = "image", columnDefinition = "LONGTEXT")
    private String image; // Base64 or URL

    @Positive(message = "Số tín chỉ phải lớn hơn 0")
    @Column(name = "credits", nullable = false)
    private Integer credits;

    @NotBlank(message = "Tên giảng viên không được để trống")
    @Column(name = "lecturer", nullable = false, length = 100)
    private String lecturer;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @Column(name = "max_students")
    private Integer maxStudents = 50;

    @Column(name = "enrolled_count")
    private Integer enrolledCount = 0;

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @ToString.Exclude
    private List<Enrollment> enrollments = new ArrayList<>();

    public boolean isAvailable() {
        return enrolledCount < maxStudents;
    }

    public void incrementEnrollment() {
        this.enrolledCount++;
    }

    public void decrementEnrollment() {
        if (this.enrolledCount > 0) {
            this.enrolledCount--;
        }
    }
}
