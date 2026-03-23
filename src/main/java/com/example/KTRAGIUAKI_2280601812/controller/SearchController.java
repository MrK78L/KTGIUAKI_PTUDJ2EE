package com.example.KTRAGIUAKI_2280601812.controller;

import com.example.KTRAGIUAKI_2280601812.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/search")
@RequiredArgsConstructor
public class SearchController {
    private final CourseService courseService;

    @GetMapping
    public String search(@RequestParam String keyword,
                        @RequestParam(defaultValue = "0") int page,
                        Model model) {
        Pageable pageable = PageRequest.of(page, 5, Sort.by("id").descending());
        model.addAttribute("courses", courseService.searchCourses(keyword, pageable));
        model.addAttribute("keyword", keyword);
        model.addAttribute("currentPage", page);
        
        return "search-results";
    }
}
