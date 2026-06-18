package com.dolphin.spring_data_jpa_ex.service;

import com.dolphin.spring_data_jpa_ex.dto.StudentStatistics;
import com.dolphin.spring_data_jpa_ex.model.Student;
import java.util.List;

public interface StudentService {
    List<Student> getAllStudents();
    List<Student> searchStudents(String query);
    Student getStudentByRollNo(int rollNo);
    void saveStudent(Student student);
    void deleteStudent(int rollNo);
    StudentStatistics calculateStatistics(List<Student> students);
}
