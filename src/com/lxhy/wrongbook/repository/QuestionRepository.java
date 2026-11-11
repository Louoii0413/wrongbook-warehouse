package com.lxhy.wrongbook.repository;

import com.lxhy.wrongbook.entity.Question;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class QuestionRepository {
    private List<Question> dataList = new ArrayList<>();
    private final String filePath = "question.txt";

    public void loadFromFile() {
        File f = new File(filePath);
        if (!f.exists()) {
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 5) {
                    long id = Long.parseLong(parts[0]);
                    String tag = parts[1];
                    String content = parts[2];
                    String answer = parts[3];
                    int wc = Integer.parseInt(parts[4]);
                    Question q = new Question(id, tag, content, answer);
                    while (q.getWrongCount() < wc) {
                        q.addWrongOnce();
                    }
                    dataList.add(q);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void saveToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            for (Question q : dataList) {
                String line = q.getId() + "|"
                        + q.getTag() + "|"
                        + q.getContent() + "|"
                        + q.getAnswer() + "|"
                        + q.getWrongCount();
                bw.write(line);
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void add(Question q) {
        dataList.add(q);
    }

    public List<Question> findAll() {
        return new ArrayList<>(dataList);
    }

    public void clear() {
        dataList.clear();
    }
}

