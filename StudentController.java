package com.StudentManagementSystem.miniprojectModule7.controller;

import com.StudentManagementSystem.miniprojectModule7.model.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.StudentManagementSystem.miniprojectModule7.service.StudentService;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(final StudentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<String> createStudent(@RequestBody Student student) {
        service.addStudent(student);
        return ResponseEntity.status(HttpStatus.CREATED).body("Student Added Successfully!");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id) {
        return ResponseEntity.ok(service.getStudent(id));
    }

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(service.getAllStudents());
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateStudent(@PathVariable Long id, @RequestBody Student student) {
        student.setId(id);
        service.updateStudent(id, student);
        return ResponseEntity.ok("Student Updated Successfully!");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        service.deleteStudent(id);
        return ResponseEntity.ok("Student Deleted Successfully!");
    }

    @GetMapping("/course/{course}")
    public List<Student> getStudentsByCourse(@PathVariable String course) {
        return service.getStudentsBYCourse(course);
    }

    @GetMapping("/marks/{minMarks}")
    public List<Student> getStudentsByMinMarks(@PathVariable int minMarks) {
        return service.getStudentsByMinMarks(minMarks);
    }

    @GetMapping("/sort/marks")
    public List<Student> getStudentsSortedByMarks() {
        return service.getStudentsSortedByMarksDesc();
    }

    @GetMapping("/top/{n}")
    public List<Student> getTopStudents(@PathVariable int n) {
        return service.getTopNStudents(n);
    }

    @PatchMapping("/{id}/marks/{marks}")
    public ResponseEntity<String> updateMarks(@PathVariable Long id, @PathVariable int marks) {
        service.updateMarksOnly(id, marks);
        return ResponseEntity.ok("Student Marks Updated Successfully!");
    }

    @GetMapping("/search")
    public List<Student> searchStudents(@RequestParam String name) {
        return service.searchStudentsByName(name);
    }
}
