package com.example.KTRAGIUAKI_2280601812.service;

import com.example.KTRAGIUAKI_2280601812.dto.CourseDTO;
import com.example.KTRAGIUAKI_2280601812.entity.Category;
import com.example.KTRAGIUAKI_2280601812.entity.Course;
import com.example.KTRAGIUAKI_2280601812.repository.CategoryRepository;
import com.example.KTRAGIUAKI_2280601812.repository.CourseRepository;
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
public class CourseService {
    private final CourseRepository courseRepository;
    private final CategoryRepository categoryRepository;

    public Page<Course> getAllCourses(Pageable pageable) {
        return courseRepository.findAll(pageable);
    }

    public Page<Course> getCoursesByCategory(Long categoryId, Pageable pageable) {
        return courseRepository.findByCategory(categoryId, pageable);
    }

    public Page<Course> searchCourses(String keyword, Pageable pageable) {
        return courseRepository.searchByNameOrLecturer(keyword, pageable);
    }

    public List<Course> searchCoursesByName(String name) {
        return courseRepository.findByNameContainingIgnoreCase(name);
    }

    public Optional<Course> getCourseById(Long id) {
        return courseRepository.findById(id);
    }

    public Course createCourse(CourseDTO courseDTO) {
        Optional<Category> category = categoryRepository.findById(courseDTO.getCategoryId());
        if (category.isEmpty()) {
            throw new RuntimeException("Danh mục không tồn tại");
        }

        Course course = new Course();
        course.setName(courseDTO.getName());
        course.setDescription(courseDTO.getDescription());
        course.setImage(courseDTO.getImage());
        course.setCredits(courseDTO.getCredits());
        course.setLecturer(courseDTO.getLecturer());
        course.setCategory(category.get());
        course.setMaxStudents(courseDTO.getMaxStudents() != null ? courseDTO.getMaxStudents() : 50);
        course.setEnrolledCount(0);

        return courseRepository.save(course);
    }

    public Course updateCourse(Long id, CourseDTO courseDTO) {
        Optional<Course> optionalCourse = courseRepository.findById(id);
        if (optionalCourse.isEmpty()) {
            throw new RuntimeException("Học phần không tồn tại");
        }

        Course course = optionalCourse.get();
        course.setName(courseDTO.getName());
        course.setDescription(courseDTO.getDescription());
        course.setImage(courseDTO.getImage());
        course.setCredits(courseDTO.getCredits());
        course.setLecturer(courseDTO.getLecturer());

        if (courseDTO.getCategoryId() != null) {
            Optional<Category> category = categoryRepository.findById(courseDTO.getCategoryId());
            category.ifPresent(course::setCategory);
        }

        if (courseDTO.getMaxStudents() != null) {
            course.setMaxStudents(courseDTO.getMaxStudents());
        }

        return courseRepository.save(course);
    }

    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }

    public CourseDTO convertToDTO(Course course) {
        CourseDTO dto = new CourseDTO();
        dto.setId(course.getId());
        dto.setName(course.getName());
        dto.setDescription(course.getDescription());
        dto.setImage(course.getImage());
        dto.setCredits(course.getCredits());
        dto.setLecturer(course.getLecturer());
        dto.setCategoryId(course.getCategory().getId());
        dto.setCategoryName(course.getCategory().getName());
        dto.setMaxStudents(course.getMaxStudents());
        dto.setEnrolledCount(course.getEnrolledCount());
        return dto;
    }

    public Course convertFromDTO(CourseDTO dto) {
        Course course = new Course();
        course.setName(dto.getName());
        course.setDescription(dto.getDescription());
        course.setImage(dto.getImage());
        course.setCredits(dto.getCredits());
        course.setLecturer(dto.getLecturer());
        course.setMaxStudents(dto.getMaxStudents() != null ? dto.getMaxStudents() : 50);
        return course;
    }
}
