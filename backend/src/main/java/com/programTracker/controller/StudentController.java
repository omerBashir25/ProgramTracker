package com.programTracker.controller;

import com.programTracker.repository.StudentRepository;

import com.programTracker.model.Course;
import com.programTracker.model.Student;
//import com.programTracker.repository.StudentRepository;
import org.springframework.web.bind.annotation.*;
//import com.programTracker.model.Student;
import com.programTracker.repository.CourseRepository;
//import org.springframework.beans.factory.annotation.Autowired;
 //import org.springframework.web.bind.annotation.*;
import com.programTracker.dto.AvailableCoursesDTO;

 import com.programTracker.dto.StudentProgressDTO;
import com.programTracker.service.StudentService;
import java.util.List;
import java.util.Set;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/students")
public class StudentController {

    
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final StudentService studentService;
    
    public StudentController(StudentRepository studentRepository, CourseRepository courseRepository, StudentService studentService) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.studentService = studentService;
    }
    @GetMapping
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Integer id) {
        return studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found with id " + id));
    }
    
    @GetMapping("/search")
    public List<Student> searchStudentsByName(@RequestParam String name) {
        return studentRepository.findByStudentNameContainingIgnoreCase(name);
    }

    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentRepository.save(student);
    }

    @GetMapping("/{id}/courses")
    public Set<Course> getCompletedCourses(@PathVariable Integer id) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found with id " + id));
        return student.getCompletedCourses();
    }
    
    @PostMapping("/{id}/courses")
     public Student markCourseCompleted (@PathVariable Integer id, @RequestBody Map<String, String> body){
         Student student = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found with id " + id));
         
         String courseId = body.get("courseId");
            
         Course course = courseRepository.findById(courseId).orElseThrow(() -> new RuntimeException("Course not found with id " + courseId));
            
         student.getCompletedCourses().add(course);
            
         student.setTotalCredits(student.getTotalCredits()+course.getCredits());
            
            return studentRepository.save(student);
     }

     @GetMapping("{id}/progress")
     public StudentProgressDTO getStudentProgress(@PathVariable Integer id){
      return studentService.calculateProgress(id);
     }

     @GetMapping("/{id}/available-courses")
     public AvailableCoursesDTO getAvailableCoursesDTO(@PathVariable Integer id) {
        return studentService.findAvailableCourses(id);
     }
     
}
