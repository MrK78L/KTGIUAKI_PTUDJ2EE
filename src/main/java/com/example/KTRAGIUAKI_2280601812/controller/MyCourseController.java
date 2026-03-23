package com.example.KTRAGIUAKI_2280601812.controller;

import com.example.KTRAGIUAKI_2280601812.entity.Student;
import com.example.KTRAGIUAKI_2280601812.service.EnrollmentService;
import com.example.KTRAGIUAKI_2280601812.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/my-courses")
@RequiredArgsConstructor
public class MyCourseController {
    private final EnrollmentService enrollmentService;
    private final StudentService studentService;

    @GetMapping
    public String myCoursesPage(@RequestParam(defaultValue = "0") int page,
                               Authentication authentication,
                               Model model) {
        Student student = studentService.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Sinh viên không tìm thấy"));

        Pageable pageable = PageRequest.of(page, 5, Sort.by("id").descending());
        model.addAttribute("courses", enrollmentService.getStudentCourses(student.getId(), pageable));
        model.addAttribute("enrollments", enrollmentService.getStudentEnrollments(student.getId(), pageable));
        model.addAttribute("student", student);
        model.addAttribute("currentPage", page);

        // Get list of enrolled course IDs to mark as enrolled
        model.addAttribute("enrolledCourseIds", 
                enrollmentService.getStudentCoursesNotPaged(student.getId()).stream()
                    .map(c -> c.getId())
                    .toList());

        return "my-courses";
    }
}
