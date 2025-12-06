package com.ra.service;

import com.ra.model.Question;
import com.ra.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class QuestionService {
    @Autowired
    private QuestionRepository questionRepository;

    public List<Question> findByExamId(Long examId) {
        return questionRepository.findByExam_Id(examId);
    }
    @Transactional
    public void save(Question question) {
        try {
            questionRepository.save(question);
        }catch (Exception e){
            throw new RuntimeException("Khong luu duoc :"+e.getMessage());
        }
    }
    public Question findById(Long id){
        return questionRepository.findById(id);
    }
}
