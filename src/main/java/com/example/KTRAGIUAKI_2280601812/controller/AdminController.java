package com.example.KTRAGIUAKI_2280601812.controller;

import com.example.KTRAGIUAKI_2280601812.dto.CourseDTO;
import com.example.KTRAGIUAKI_2280601812.entity.Course;
import com.example.KTRAGIUAKI_2280601812.service.CategoryService;
import com.example.KTRAGIUAKI_2280601812.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {
    private final CourseService courseService;
    private final CategoryService categoryService;

    // Course CRUD
    @GetMapping("/courses")
    public String listCourses(@RequestParam(defaultValue = "0") int page, Model model) {
        Pageable pageable = PageRequest.of(page, 5, Sort.by("id").descending());
        model.addAttribute("courses", courseService.getAllCourses(pageable));
        model.addAttribute("currentPage", page);
        return "admin/course-list";
    }

    @GetMapping("/courses/create")
    public String showCreateCourseForm(Model model) {
        model.addAttribute("courseDTO", new CourseDTO());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "admin/course-form";
    }

    @PostMapping("/courses/create")
    public String createCourse(@Valid @ModelAttribute("courseDTO") CourseDTO courseDTO,
                               BindingResult bindingResult,
                               Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", categoryService.getAllCategories());
            return "admin/course-form";
        }

        try {
            courseService.createCourse(courseDTO);
            return "redirect:/admin/courses";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("categories", categoryService.getAllCategories());
            return "admin/course-form";
        }
    }

    @GetMapping("/courses/edit/{id}")
    public String showEditCourseForm(@PathVariable Long id, Model model) {
        Course course = courseService.getCourseById(id)
                .orElseThrow(() -> new RuntimeException("Học phần không tồn tại"));
        
        CourseDTO courseDTO = courseService.convertToDTO(course);
        model.addAttribute("courseDTO", courseDTO);
        model.addAttribute("categories", categoryService.getAllCategories());
        return "admin/course-form";
    }

    @PostMapping("/courses/edit/{id}")
    public String updateCourse(@PathVariable Long id,
                               @Valid @ModelAttribute("courseDTO") CourseDTO courseDTO,
                               BindingResult bindingResult,
                               Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", categoryService.getAllCategories());
            return "admin/course-form";
        }

        try {
            courseService.updateCourse(id, courseDTO);
            return "redirect:/admin/courses";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("categories", categoryService.getAllCategories());
            return "admin/course-form";
        }
    }

    @PostMapping("/courses/delete/{id}")
    public String deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return "redirect:/admin/courses";
    }

    // Category Management
    @GetMapping("/categories")
    public String listCategories(Model model) {
        model.addAttribute("categories", categoryService.getAllCategories());
        return "admin/category-list";
    }
}
