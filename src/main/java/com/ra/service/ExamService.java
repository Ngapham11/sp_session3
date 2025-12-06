package com.ra.service;

import com.ra.model.Exam;
import com.ra.repository.ExamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ExamService {
    @Autowired
    private ExamRepository examRepository;
    public Page<Exam> findAll(Pageable pageable) {
       return examRepository.findAll(pageable);
    }
    @Transactional
    public boolean save(Exam exam) {
       try {
           examRepository.save(exam);
           return true;
       }catch (Exception e){
           throw new RuntimeException("Khong luu duoc :"+e.getMessage());
       }
    }
    public Exam findById(Long id) {
        try {
           return examRepository.findById(id);
        } catch (Exception e) {
            throw new RuntimeException("Khong tim thay :" + e.getMessage());
        }
    }
}
