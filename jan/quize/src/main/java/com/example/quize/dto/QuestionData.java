package com.example.quize.dto;

public class QuestionData {
    private Integer id;
    private String question;
    private int qid;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public int getQid() {
        return qid;
    }

    public void setQid(int qid) {
        this.qid = qid;
    }

    @Override
    public String toString() {
        return "QuestionData{" +
                "id=" + id +
                ", question='" + question + '\'' +
                ", qid=" + qid +
                '}';
    }
}
