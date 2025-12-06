package com.ra.controller;

import com.ra.model.Answer;
import com.ra.model.Exam;
import com.ra.model.Question;
import com.ra.service.AnswerService;
import com.ra.service.ExamService;
import com.ra.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/")
public class ExamController {
    @Autowired
    private ExamService examService;
    @Autowired
    private QuestionService questionService;
    @Autowired
    private AnswerService answerService;
    @GetMapping("")
    public String homeExam(@RequestParam(name = "page",defaultValue = "1")int page,
                           @RequestParam(name = "size",defaultValue = "3")int size,
                           Model model) {
        Page<Exam> examPage = examService.findAll(PageRequest.of(page - 1, size,Sort.by(Sort.Direction.DESC,"id")));
        List<Integer> pages = new ArrayList<>();
        int totalPages = examPage.getTotalPages();
        if (totalPages > 0) {
        for (int i=1;i<=totalPages;i++) {
           pages.add(i);
        }
        }
        model.addAttribute("pages",pages);
        model.addAttribute("page",page);
        model.addAttribute("examPage",examPage);
        model.addAttribute("examEntities",examPage.getContent());
        return "home_exam";

    }
    @PostMapping("add_exam")
    public String addExam(Exam exam,Model model) {
        examService.save(exam);
            return "redirect:/";
        }
   @GetMapping("exam_question/{id}")
    public String examQuestion(@PathVariable Long id, Model model) {
      List<Question> questionList= questionService.findByExamId(id);
      model.addAttribute("ExamId",id);
      model.addAttribute("exam",examService.findById(id));
      model.addAttribute("questionList",questionList);
      return "exam_question";
   }
   @GetMapping("add_question/{id}")
   public String addQuestion(@PathVariable Long id, Model model) {
        model.addAttribute("ExamId",id);
        return  "add_question";
   }
   @PostMapping("add_question/{id}")
    public String addQuestion(@PathVariable Long id, Question question) {
        question.setExam(examService.findById(id));
        questionService.save(question);
        return "redirect:/";
   }
   @GetMapping("answer/{id}")
    public String answer(@PathVariable Long id, Model model) {
        List<Answer> answerList =answerService.findByQuestionId(id) ;
        Question question = questionService.findById(id) ;
        model.addAttribute("question",question);
        model.addAttribute("answerList",answerList);
        return "answer";
   }
   @PostMapping("add_answer/{id}")
    public String add_answer(@PathVariable Long id, Answer answer) {
        answer.setQuestion(questionService.findById(id));
        answer.setId(null);
        answerService.save(answer);
        return "redirect:/";
   }
}
