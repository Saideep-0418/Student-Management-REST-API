package com.StudentManagementSystem.miniprojectModule7.DAO;

import com.StudentManagementSystem.miniprojectModule7.model.Student;

import java.util.List;

public interface StudentDao {
    void insertStudent(Student student);
    Student getStudentsById(Long id);
    List<Student> findAllStudents();
    void updateStudent(Long id, Student student);
    void deleteStudent(Long id);
    List<Student> findStudentsByCourse(String course);
    List<Student> findStudentsByMinMarks(int minMarks);
    List<Student> sortStudentsByMarksDec();
    List<Student> findTopNStudents(int n);
    void updateStudentMarks(Long id, int marks);
    List<Student> searchStudentsByName(String name);
}
