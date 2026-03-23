package com.example.KTRAGIUAKI_2280601812.service;

import com.example.KTRAGIUAKI_2280601812.dto.EnrollmentDTO;
import com.example.KTRAGIUAKI_2280601812.entity.Course;
import com.example.KTRAGIUAKI_2280601812.entity.Enrollment;
import com.example.KTRAGIUAKI_2280601812.entity.Student;
import com.example.KTRAGIUAKI_2280601812.repository.CourseRepository;
import com.example.KTRAGIUAKI_2280601812.repository.EnrollmentRepository;
import com.example.KTRAGIUAKI_2280601812.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public Enrollment enrollStudentInCourse(Long studentId, Long courseId) throws Exception {
        Optional<Student> optionalStudent = studentRepository.findById(studentId);
        Optional<Course> optionalCourse = courseRepository.findById(courseId);

        if (optionalStudent.isEmpty()) {
            throw new Exception("Sinh viên không tồn tại");
        }
        if (optionalCourse.isEmpty()) {
            throw new Exception("Học phần không tồn tại");
        }

        Student student = optionalStudent.get();
        Course course = optionalCourse.get();

        if (enrollmentRepository.existsByStudentAndCourse(student, course)) {
            throw new Exception("Sinh viên đã đăng ký học phần này");
        }

        if (!course.isAvailable()) {
            throw new Exception("Học phần đã hết chỗ");
        }

        Enrollment enrollment = new Enrollment(student, course);
        enrollment.setStatus("ACTIVE");

        enrollmentRepository.save(enrollment);
        
        // Update course enrollment count
        course.incrementEnrollment();
        courseRepository.save(course);

        return enrollment;
    }

    public void removeEnrollment(Long enrollmentId) throws Exception {
        Optional<Enrollment> optionalEnrollment = enrollmentRepository.findById(enrollmentId);
        if (optionalEnrollment.isEmpty()) {
            throw new Exception("Đơn đăng ký không tồn tại");
        }

        Enrollment enrollment = optionalEnrollment.get();
        Course course = enrollment.getCourse();

        enrollmentRepository.delete(enrollment);

        // Update course enrollment count
        course.decrementEnrollment();
        courseRepository.save(course);
    }

    public Page<Course> getStudentCourses(Long studentId, Pageable pageable) {
        return enrollmentRepository.findCoursesByStudent(studentId, pageable);
    }

    public List<Course> getStudentCoursesNotPaged(Long studentId) {
        Optional<Student> student = studentRepository.findById(studentId);
        if (student.isEmpty()) {
            throw new RuntimeException("Sinh viên không tồn tại");
        }
        
        List<Enrollment> enrollments = enrollmentRepository.findByStudent(student.get());
        return enrollments.stream().map(Enrollment::getCourse).toList();
    }

    public Page<Enrollment> getStudentEnrollments(Long studentId, Pageable pageable) {
        Optional<Student> student = studentRepository.findById(studentId);
        if (student.isEmpty()) {
            throw new RuntimeException("Sinh viên không tồn tại");
        }
        return enrollmentRepository.findByStudent(student.get(), pageable);
    }

    public boolean isStudentEnrolledInCourse(Long studentId, Long courseId) {
        Optional<Student> student = studentRepository.findById(studentId);
        Optional<Course> course = courseRepository.findById(courseId);

        if (student.isEmpty() || course.isEmpty()) {
            return false;
        }

        return enrollmentRepository.existsByStudentAndCourse(student.get(), course.get());
    }

    public Optional<Enrollment> getEnrollmentByStudentAndCourse(Long studentId, Long courseId) {
        Optional<Student> student = studentRepository.findById(studentId);
        Optional<Course> course = courseRepository.findById(courseId);

        if (student.isEmpty() || course.isEmpty()) {
            return Optional.empty();
        }

        return enrollmentRepository.findByStudentAndCourse(student.get(), course.get());
    }

    public EnrollmentDTO convertToDTO(Enrollment enrollment) {
        return new EnrollmentDTO(
                enrollment.getId(),
                enrollment.getStudent().getId(),
                enrollment.getStudent().getUsername(),
                enrollment.getCourse().getId(),
                enrollment.getCourse().getName(),
                enrollment.getEnrollDate(),
                enrollment.getGrade(),
                enrollment.getStatus()
        );
    }
}
