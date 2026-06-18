package com.dolphin.spring_data_jpa_ex.service.impl;

import com.dolphin.spring_data_jpa_ex.dto.StudentStatistics;
import com.dolphin.spring_data_jpa_ex.model.Student;
import com.dolphin.spring_data_jpa_ex.repository.StudentRepository;
import com.dolphin.spring_data_jpa_ex.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    @Override
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    @Override
    public List<Student> searchStudents(String query) {
        return repository.findByNameContainingIgnoreCase(query);
    }

    @Override
    public Student getStudentByRollNo(int rollNo) {
        return repository.findById(rollNo)
                .orElseThrow(() -> new IllegalArgumentException("Invalid student roll number: " + rollNo));
    }

    @Override
    public void saveStudent(Student student) {
        repository.save(student);
    }

    @Override
    public void deleteStudent(int rollNo) {
        repository.deleteById(rollNo);
    }

    @Override
    public StudentStatistics calculateStatistics(List<Student> students) {
        long totalStudents = students.size();
        double averageMarks = 0.0;
        String topScorerName = "N/A";
        int topScorerMarks = 0;

        if (totalStudents > 0) {
            int sum = 0;
            int maxMarks = -1;
            Student topScorer = null;
            for (Student student : students) {
                sum += student.getMarks();
                if (student.getMarks() > maxMarks) {
                    maxMarks = student.getMarks();
                    topScorer = student;
                }
            }
            averageMarks = (double) sum / totalStudents;
            averageMarks = Math.round(averageMarks * 100.0) / 100.0;
            if (topScorer != null) {
                topScorerName = topScorer.getName();
                topScorerMarks = topScorer.getMarks();
            }
        }

        return new StudentStatistics(totalStudents, averageMarks, topScorerName, topScorerMarks);
    }
}
