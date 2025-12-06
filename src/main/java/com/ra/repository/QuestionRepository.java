package com.ra.repository;

import com.ra.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Integer> {
    Question getQuestionByExam_Id(Long examId);
    List<Question> findByExam_Id(Long examId);

    Question findById(Long id);
}
