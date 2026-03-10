package com.StudentManagementSystem.miniprojectModule7.DAO;

import com.StudentManagementSystem.miniprojectModule7.exceptionhandler.StudentNotFoundException;
import com.StudentManagementSystem.miniprojectModule7.model.Student;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import com.StudentManagementSystem.miniprojectModule7.rowmapper.StudentRowMapper;

import java.util.List;

@Repository
public class StudentDaoImpl implements StudentDao {

    private final JdbcTemplate jdbcTemplate;

    public StudentDaoImpl(final JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void insertStudent(Student student) {
        String sql = "INSERT INTO students(name, email, course, marks) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql, student.getName(), student.getEmail(), student.getCourse(), student.getMarks());
    }

    @Override
    public Student getStudentsById(Long id) {
        String sql = "SELECT * FROM students WHERE id = ?";
        try {
            return jdbcTemplate.queryForObject(sql, new StudentRowMapper(), id);
        }
        catch (EmptyResultDataAccessException ex) {
            throw new StudentNotFoundException("Student not found with id: " + id);
        }
    }

    @Override
    public List<Student> findAllStudents() {
        String sql = "SELECT * FROM students";
        return jdbcTemplate.query(sql, new StudentRowMapper());
    }

    @Override
    public void updateStudent(Long id, Student student) {
        String sql = "UPDATE students SET name = ?, email = ?, course = ?, marks = ? WHERE id = ?";
        int rowsAffected = jdbcTemplate.update(sql, student.getName(), student.getEmail(), student.getCourse(), student.getMarks(), id);

        if (rowsAffected == 0) {
            throw new StudentNotFoundException("Cannot found a Student with this ID: " +id + " to update!");
        }
    }

    @Override
    public void deleteStudent(Long id) {
        String sql = "DELETE FROM students WHERE id = ?";
        int rowsAffected = jdbcTemplate.update(sql, id);

        if (rowsAffected == 0) {
            throw new StudentNotFoundException("Cannot found a Student with this ID: " +id + " to delete!");
        }
    }

    @Override
    public List<Student> findStudentsByCourse(String course) {
        String sql = "SELECT * FROM students WHERE course = ?";

        try {
            return jdbcTemplate.query(sql, new StudentRowMapper(), course);
        }
        catch (Exception ex) {
            throw new StudentNotFoundException("Student not found with this course: " +course);
        }
    }

    @Override
    public List<Student> findStudentsByMinMarks(int minMarks) {
        String sql = "SELECT * FROM students WHERE marks >= ?";

        try {
            return jdbcTemplate.query(sql, new StudentRowMapper(), minMarks);
        }
        catch (Exception ex) {
            throw new StudentNotFoundException("Student not found with this marks range: >= " +minMarks);
        }
    }

    @Override
    public List<Student> sortStudentsByMarksDec() {
        String sql = "SELECT * FROM students ORDER BY marks DESC";

        try {
            return jdbcTemplate.query(sql, new StudentRowMapper());
        }
        catch (Exception ex) {
            throw new StudentNotFoundException("Not enough students to sort them based on descending marks!");
        }
    }

    @Override
    public List<Student> findTopNStudents(int n) {
        String sql = "SELECT * FROM students ORDER BY marks DESC LIMIT ?";

        try {
            return jdbcTemplate.query(sql, new StudentRowMapper(), n);
        }
        catch (Exception ex) {
            throw new StudentNotFoundException("Cannot find the students!");
        }
    }

    @Override
    public void updateStudentMarks(Long id, int marks) {
        String sql = "UPDATE students SET marks = ? WHERE id = ?";
        int rowsAffected = jdbcTemplate.update(sql, marks, id);

        if(rowsAffected == 0) {
            throw new StudentNotFoundException("Student not found with id: " +id);
        }
    }

    @Override
    public List<Student> searchStudentsByName(String name) {
        String sql = "SELECT * FROM students WHERE LOWER(name) LIKE LOWER(?)";
        String pattern = "%" + name + "%";
        return jdbcTemplate.query(sql, new StudentRowMapper(), pattern);
    }
}
