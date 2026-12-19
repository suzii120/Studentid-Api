package com.example.demo;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class PatternRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int rowsCount;
    private int colsCount;

    @Column(columnDefinition = "TEXT")
    private String patternOutput;

    private LocalDateTime createdAt = LocalDateTime.now();

    public PatternRecord() {}

    public PatternRecord(int rowsCount, int colsCount, String patternOutput) {
        this.rowsCount = rowsCount;
        this.colsCount = colsCount;
        this.patternOutput = patternOutput;
    }

    public Long getId() { return id; }
    public int getRowsCount() { return rowsCount; }
    public int getColsCount() { return colsCount; }
    public String getPatternOutput() { return patternOutput; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
