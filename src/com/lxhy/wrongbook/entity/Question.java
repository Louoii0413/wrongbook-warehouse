package com.lxhy.wrongbook.entity;

public class Question {
    private long id;
    private String tag;
    private String content;
    private String answer;
    private int wrongCount;

    public Question(long id, String tag, String content, String answer) {
        this.id = id;
        this.tag = tag;
        this.content = content;
        this.answer = answer;
        this.wrongCount = 1;
    }

    public long getId() {
        return id;
    }

    public String getTag() {
        return tag;
    }

    public String getContent() {
        return content;
    }

    public String getAnswer() {
        return answer;
    }

    public int getWrongCount() {
        return wrongCount;
    }

    public void addWrongOnce() {
        this.wrongCount++;
    }

    @Override
    public String toString() {
        return id + " [" + tag + "] " + content + "（错 " + wrongCount + " 次）";
    }
}
