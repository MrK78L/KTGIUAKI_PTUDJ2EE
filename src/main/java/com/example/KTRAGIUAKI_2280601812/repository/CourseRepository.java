package com.example.KTRAGIUAKI_2280601812.repository;

import com.example.KTRAGIUAKI_2280601812.entity.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    Page<Course> findAll(Pageable pageable);
    
    @Query("SELECT c FROM Course c WHERE c.category.id = :categoryId")
    Page<Course> findByCategory(@Param("categoryId") Long categoryId, Pageable pageable);
    
    @Query("SELECT c FROM Course c WHERE LOWER(c.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<Course> searchByName(@Param("keyword") String keyword, Pageable pageable);
    
    @Query("SELECT c FROM Course c WHERE LOWER(c.name) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(c.lecturer) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<Course> searchByNameOrLecturer(@Param("keyword") String keyword, Pageable pageable);
    
    List<Course> findByNameContainingIgnoreCase(String name);
}
