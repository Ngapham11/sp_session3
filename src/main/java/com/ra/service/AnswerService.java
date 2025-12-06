package com.ra.service;

import com.ra.model.Answer;
import com.ra.repository.AnswerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AnswerService {
    @Autowired
    private AnswerRepository answerRepository;
    public List<Answer> findByQuestionId(Long questionId) {
        return answerRepository.findByQuestion_Id(questionId);
    }
    @Transactional
    public Answer save(Answer answer) {
        return answerRepository.save(answer);
    }
}
