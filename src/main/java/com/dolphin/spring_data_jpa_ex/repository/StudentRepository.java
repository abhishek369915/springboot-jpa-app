package com.dolphin.spring_data_jpa_ex.repository;

import com.dolphin.spring_data_jpa_ex.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Integer> {
    List<Student> findByNameContainingIgnoreCase(String name);
}