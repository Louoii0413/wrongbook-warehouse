package com.lxhy.wrongbook.repository;

import com.lxhy.wrongbook.entity.Question;
import java.util.*;

public class QuestionBook {
    private List<Question> list = new ArrayList<>();
    private long nextId = 1;

    public void add(String tag, String content, String answer) {
        Question q = new Question(nextId, tag, content, answer);
        list.add(q);
        nextId++;
    }

    public List<Question> findAll() {
        return new ArrayList<>(list);
    }

    public Question findById(long id) {
        for (Question q : list) {
            if (q.getId() == id) {
                return q;
            }
        }
        return null;
    }

    public int size() {
        return list.size();
    }

    public void removeByTagWrong(String tag) {
        for (Question q : list) {
            if (q.getTag().equals(tag)) {
                list.remove(q);
            }
        }
    }

    public void removeByTag(String tag) {
        Iterator<Question> it = list.iterator();
        while (it.hasNext()) {
            Question q = it.next();
            if (q.getTag().equals(tag)) {
                it.remove();
            }
        }
    }

    public int importBatch(List<Question> raw) {
        Set<Long> existIds = new HashSet<>();
        for (Question q : list) {
            existIds.add(q.getId());
        }
        int before = list.size();
        for (Question q : raw) {
            if (existIds.add(q.getId())) {
                list.add(q);
            }
        }
        return list.size() - before;
    }

    // ========== 任务五：countByTag ==========
    public TreeMap<String, Integer> countByTag() {
        HashMap<String, Integer> hashMap = new HashMap<>();
        for (Question q : list) {
            hashMap.merge(q.getTag(), 1, Integer::sum);
        }
        return new TreeMap<>(hashMap);
    }
}
