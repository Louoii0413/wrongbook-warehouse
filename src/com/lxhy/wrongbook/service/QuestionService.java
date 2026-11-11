package com.lxhy.wrongbook.service;

import com.lxhy.wrongbook.entity.Question;
import com.lxhy.wrongbook.repository.QuestionRepository;
import com.lxhy.wrongbook.repository.QuestionBook;

import java.util.List;
import java.util.TreeMap;

public class QuestionService {
    private QuestionRepository repo = new QuestionRepository();
    private QuestionBook book = new QuestionBook();

    public void load() {
        repo.loadFromFile();
    }

    public void save() {
        repo.saveToFile();
    }

    public void addQuestion(Question q) {
        repo.add(q);
    }

    public List<Question> listAll() {
        return repo.findAll();
    }

    public QuestionBook getQuestionBook() {
        return book;
    }

    public TreeMap<String, Integer> statByTag() {
        return book.countByTag();
    }
}
