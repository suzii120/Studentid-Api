package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PatternRepository extends JpaRepository<PatternRecord, Long> {
}
