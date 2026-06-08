package com.re.controller;

import com.re.model.Course;
import com.re.service.CourseService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@Slf4j
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses() {
        log.info("Đã gọi method: getAllCourses | Endpoint: GET /api/courses");
        return ResponseEntity.ok(courseService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable Long id) {
        log.info("Đã gọi method: getCourseById | Endpoint: GET /api/courses/{}", id);
        try {
            return ResponseEntity.ok(courseService.findById(id));
        } catch (RuntimeException e) {
            log.error("Lỗi khi tìm khóa học: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PostMapping
    public ResponseEntity<Course> createCourse(@RequestBody Course course) {
        log.info("Đã gọi method: createCourse | Endpoint: POST /api/courses");
        return ResponseEntity.status(HttpStatus.CREATED).body(courseService.save(course));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> updateCourse(@PathVariable Long id, @RequestBody Course course) {
        log.info("Đã gọi method: updateCourse | Endpoint: PUT /api/courses/{}", id);
        try {
            return ResponseEntity.ok(courseService.update(id, course));
        } catch (RuntimeException e) {
            log.error("Lỗi khi cập nhật khóa học: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        log.info("Đã gọi method: deleteCourse | Endpoint: DELETE /api/courses/{}", id);
        try {
            courseService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            log.error("Lỗi khi xóa khóa học: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}