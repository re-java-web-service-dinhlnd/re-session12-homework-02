package com.re.service;

import com.re.model.Course;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
@Slf4j
public class CourseService {
    private final List<Course> courses = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public List<Course> getAll() {
        return courses;
    }

    public Course findById(Long id) {
        return courses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> {
                    log.warn("Không tìm thấy khóa học với ID: {}", id);
                    return new RuntimeException("Course not found with id: " + id);
                });
    }

    public Course save(Course course) {
        course.setId(idCounter.getAndIncrement());
        courses.add(course);
        log.info("Tạo mới thành công khóa học: {}", course.getCourseName());
        return course;
    }

    public Course update(Long id, Course updatedCourse) {
        Course existing = findById(id);
        existing.setCourseName(updatedCourse.getCourseName());
        existing.setInstructor(updatedCourse.getInstructor());
        existing.setDurationHours(updatedCourse.getDurationHours());
        existing.setFee(updatedCourse.getFee());

        log.info("Cập nhật thành công khóa học ID: {}", id);
        return existing;
    }

    public void delete(Long id) {
        Course existing = findById(id);
        courses.remove(existing);
        log.info("Xóa thành công khóa học ID: {}", id);
    }
}
