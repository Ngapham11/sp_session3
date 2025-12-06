package com.ra.repository;

import com.ra.model.Exam;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExamRepository extends JpaRepository<Exam, Integer> {
    List<Exam> getExamsById(Long id);

    Exam findById(Long id);
}
