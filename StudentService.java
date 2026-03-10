package com.StudentManagementSystem.miniprojectModule7.service;

import com.StudentManagementSystem.miniprojectModule7.DAO.StudentDao;
import com.StudentManagementSystem.miniprojectModule7.model.Student;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentDao dao;

    public StudentService(StudentDao dao) {
        this.dao = dao;
    }

    public void addStudent(Student student) {
        dao.insertStudent(student);
    }

    public Student getStudent(Long id) {
        return dao.getStudentsById(id);
    }

    public List<Student> getAllStudents() {
        return dao.findAllStudents();
    }

    public void updateStudent(Long id, Student student) {
        dao.updateStudent(id, student);
    }

    public void deleteStudent(Long id) {
        dao.deleteStudent(id);
    }

    public List<Student> getStudentsBYCourse(String course) {
        return dao.findStudentsByCourse(course);
    }

    public List<Student> getStudentsByMinMarks(int minMarks) {
        return dao.findStudentsByMinMarks(minMarks);
    }

    public List<Student> getStudentsSortedByMarksDesc() {
        return dao.sortStudentsByMarksDec();
    }

    public List<Student> getTopNStudents(int n) {
        return dao.findTopNStudents(n);
    }

    public void updateMarksOnly(Long id, int marks) {
        dao.updateStudentMarks(id, marks);
    }

    public List<Student> searchStudentsByName(String name) {
        return dao.searchStudentsByName(name);
    }
}
