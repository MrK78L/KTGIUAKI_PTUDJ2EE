package com.example.KTRAGIUAKI_2280601812.controller;

import com.example.KTRAGIUAKI_2280601812.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping({"/", "/home"})
@RequiredArgsConstructor
public class HomeController {
    private final CourseService courseService;
    private static final int PAGE_SIZE = 5;

    @GetMapping
    public String home(@RequestParam(defaultValue = "0") int page, 
                       @RequestParam(required = false) String keyword,
                       Model model) {
        Pageable pageable = PageRequest.of(page, PAGE_SIZE, Sort.by("id").descending());
        
        if (keyword != null && !keyword.isEmpty()) {
            model.addAttribute("courses", courseService.searchCourses(keyword, pageable));
            model.addAttribute("keyword", keyword);
        } else {
            model.addAttribute("courses", courseService.getAllCourses(pageable));
        }
        
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", PAGE_SIZE);
        
        return "home";
    }

    @GetMapping("/access-denied")
    public String accessDenied() {
        return "access-denied";
    }
}
