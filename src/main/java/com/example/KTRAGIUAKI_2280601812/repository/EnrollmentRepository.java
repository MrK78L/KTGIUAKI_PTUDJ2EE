package com.example.KTRAGIUAKI_2280601812.repository;

import com.example.KTRAGIUAKI_2280601812.entity.Enrollment;
import com.example.KTRAGIUAKI_2280601812.entity.Student;
import com.example.KTRAGIUAKI_2280601812.entity.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    Optional<Enrollment> findByStudentAndCourse(Student student, Course course);
    
    Page<Enrollment> findByStudent(Student student, Pageable pageable);
    
    @Query("SELECT e.course FROM Enrollment e WHERE e.student.id = :studentId")
    Page<Course> findCoursesByStudent(@Param("studentId") Long studentId, Pageable pageable);
    
    List<Enrollment> findByStudent(Student student);
    
    List<Enrollment> findByCourse(Course course);
    
    boolean existsByStudentAndCourse(Student student, Course course);
    
    long countByCourse(Course course);
}
