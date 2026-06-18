package com.dolphin.spring_data_jpa_ex.controller;

import com.dolphin.spring_data_jpa_ex.dto.StudentStatistics;
import com.dolphin.spring_data_jpa_ex.model.Student;
import com.dolphin.spring_data_jpa_ex.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping({"/", "/students"})
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping
    public String viewDashboard(@RequestParam(value = "search", required = false) String search, Model model) {
        List<Student> students;
        if (search != null && !search.trim().isEmpty()) {
            students = studentService.searchStudents(search.trim());
            model.addAttribute("searchQuery", search);
        } else {
            students = studentService.getAllStudents();
        }

        model.addAttribute("students", students);

        // Calculate and add statistics using the service layer
        StudentStatistics stats = studentService.calculateStatistics(students);
        model.addAttribute("totalStudents", stats.getTotalStudents());
        model.addAttribute("averageMarks", stats.getAverageMarks());
        model.addAttribute("topScorerName", stats.getTopScorerName());
        model.addAttribute("topScorerMarks", stats.getTopScorerMarks());

        return "index";
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {
        Student student = new Student();
        model.addAttribute("student", student);
        model.addAttribute("isEdit", false);
        return "student-form";
    }

    @PostMapping("/save")
    public String saveStudent(@ModelAttribute("student") Student student) {
        studentService.saveStudent(student);
        return "redirect:/students";
    }

    @GetMapping("/edit/{rollNo}")
    public String showEditForm(@PathVariable("rollNo") int rollNo, Model model) {
        Student student = studentService.getStudentByRollNo(rollNo);
        model.addAttribute("student", student);
        model.addAttribute("isEdit", true);
        return "student-form";
    }

    @GetMapping("/delete/{rollNo}")
    public String deleteStudent(@PathVariable("rollNo") int rollNo) {
        studentService.deleteStudent(rollNo);
        return "redirect:/students";
    }
}