package com.dolphin.spring_data_jpa_ex.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentStatistics {
    private long totalStudents;
    private double averageMarks;
    private String topScorerName;
    private int topScorerMarks;
}
