package com.example.KTRAGIUAKI_2280601812.controller;

import com.example.KTRAGIUAKI_2280601812.entity.Student;
import com.example.KTRAGIUAKI_2280601812.service.EnrollmentService;
import com.example.KTRAGIUAKI_2280601812.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/enroll")
@RequiredArgsConstructor
public class EnrollmentController {
    private final EnrollmentService enrollmentService;
    private final StudentService studentService;

    @PostMapping("/course/{courseId}")
    public String enrollCourse(@PathVariable Long courseId,
                               Authentication authentication,
                               RedirectAttributes redirectAttributes) {
        try {
            Student student = studentService.findByUsername(authentication.getName())
                    .orElseThrow(() -> new RuntimeException("Sinh viên không tìm thấy"));

            enrollmentService.enrollStudentInCourse(student.getId(), courseId);
            redirectAttributes.addFlashAttribute("message", "Đăng ký học phần thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/home";
    }

    @PostMapping("/remove/{enrollmentId}")
    public String removeEnrollment(@PathVariable Long enrollmentId,
                                   RedirectAttributes redirectAttributes) {
        try {
            enrollmentService.removeEnrollment(enrollmentId);
            redirectAttributes.addFlashAttribute("message", "Hủy đăng ký thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/my-courses";
    }

    @GetMapping("/my-courses")
    public String myCoursesRedirect() {
        return "redirect:/my-courses";
    }
}
