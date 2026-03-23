package com.example.KTRAGIUAKI_2280601812.config;

import com.example.KTRAGIUAKI_2280601812.entity.Category;
import com.example.KTRAGIUAKI_2280601812.entity.Course;
import com.example.KTRAGIUAKI_2280601812.entity.Role;
import com.example.KTRAGIUAKI_2280601812.entity.Student;
import com.example.KTRAGIUAKI_2280601812.repository.CategoryRepository;
import com.example.KTRAGIUAKI_2280601812.repository.CourseRepository;
import com.example.KTRAGIUAKI_2280601812.repository.RoleRepository;
import com.example.KTRAGIUAKI_2280601812.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    private final RoleRepository roleRepository;
    private final StudentRepository studentRepository;
    private final CategoryRepository categoryRepository;
    private final CourseRepository courseRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Initialize Roles
        if (roleRepository.findByName("ADMIN").isEmpty()) {
            roleRepository.save(new Role("ADMIN"));
        }
        if (roleRepository.findByName("STUDENT").isEmpty()) {
            roleRepository.save(new Role("STUDENT"));
        }

        // Initialize Admin User
        if (studentRepository.findByUsername("admin").isEmpty()) {
            Student admin = new Student();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setEmail("admin@example.com");
            admin.setFullName("Administrator");
            
            Role adminRole = roleRepository.findByName("ADMIN")
                    .orElseThrow(() -> new RuntimeException("Admin role not found"));
            admin.addRole(adminRole);
            
            studentRepository.save(admin);
        }

        // Initialize Sample Student User
        if (studentRepository.findByUsername("student").isEmpty()) {
            Student student = new Student();
            student.setUsername("student");
            student.setPassword(passwordEncoder.encode("student123"));
            student.setEmail("student@example.com");
            student.setFullName("Sinh viên");
            
            Role studentRole = roleRepository.findByName("STUDENT")
                    .orElseThrow(() -> new RuntimeException("Student role not found"));
            student.addRole(studentRole);
            
            studentRepository.save(student);
        }

        // Initialize Categories
        createCategoryIfNotExists("Tin học", "Các học phần về Tin học");
        createCategoryIfNotExists("Kỹ thuật", "Các học phần về kỹ thuật");
        createCategoryIfNotExists("Kinh doanh", "Các học phần về kinh doanh");
        createCategoryIfNotExists("Ngoại ngữ", "Các học phần về ngoại ngữ");
        createCategoryIfNotExists("Khoa học", "Các học phần về khoa học");

        // Initialize Sample Courses
        createSampleCourses();
    }

    private void createCategoryIfNotExists(String name, String description) {
        if (categoryRepository.findByName(name).isEmpty()) {
            Category category = new Category();
            category.setName(name);
            category.setDescription(description);
            categoryRepository.save(category);
        }
    }

    private void createSampleCourses() {
        Optional<Category> tinHocCat = categoryRepository.findByName("Tin học");
        Optional<Category> kyThuatCat = categoryRepository.findByName("Kỹ thuật");
        
        if (tinHocCat.isPresent() && courseRepository.findByNameContainingIgnoreCase("Java").isEmpty()) {
            Course java = new Course();
            java.setName("Lập trình Java");
            java.setDescription("Khóa học lập trình Java từ cơ bản đến nâng cao");
            java.setCredits(3);
            java.setLecturer("TS. Nguyễn Văn A");
            java.setCategory(tinHocCat.get());
            java.setMaxStudents(30);
            java.setEnrolledCount(0);
            java.setImage("https://via.placeholder.com/300x200?text=Java+Programming");
            courseRepository.save(java);
        }

        if (tinHocCat.isPresent() && courseRepository.findByNameContainingIgnoreCase("Python").isEmpty()) {
            Course python = new Course();
            python.setName("Lập trình Python");
            python.setDescription("Khóa học lập trình Python cho người bắt đầu");
            python.setCredits(3);
            python.setLecturer("TS. Trần Thị B");
            python.setCategory(tinHocCat.get());
            python.setMaxStudents(25);
            python.setEnrolledCount(0);
            python.setImage("https://via.placeholder.com/300x200?text=Python");
            courseRepository.save(python);
        }

        if (kyThuatCat.isPresent() && courseRepository.findByNameContainingIgnoreCase("Web").isEmpty()) {
            Course web = new Course();
            web.setName("Phát triển Web");
            web.setDescription("Khóa học phát triển web với HTML, CSS, JavaScript");
            web.setCredits(4);
            web.setLecturer("ThS. Lê Văn C");
            web.setCategory(kyThuatCat.get());
            web.setMaxStudents(35);
            web.setEnrolledCount(0);
            web.setImage("https://via.placeholder.com/300x200?text=Web+Development");
            courseRepository.save(web);
        }
    }
}
