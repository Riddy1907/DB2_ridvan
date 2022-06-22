package de.hda.fbi.db2.stud.entity;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="Question", schema = "DB2")
public class Question {

    @Id
    private int qiD;
    private String questionTask;
    private int solution;

    @ElementCollection
    private List<String> answers = new ArrayList<>();

    @ManyToOne //Many Questions have one Category
    private Category category;

    public Question() {
    }

    //Konstruktor
    public Question(Category category, int iD, String question, List<String> answer, int solution) {
        this.category = category;
        this.qiD = iD;
        this.questionTask = question;
        this.answers = answer;
        this.solution = solution;

    }

    public void print() {
        int cnt = 1;
        //System.out.println("ID: "+ getiD());
        System.out.println(category.getName() +"\n" + questionTask);
        for(String S: answers) {
            System.out.println((cnt++)+ " - " + S);
        }
        System.out.println("Lösung: " + solution + "\n\n");

    }

    public int getiQiD() {
        return qiD;
    }

    public String getQuestionTask() {
        return questionTask;
    }

    public int getSolution() {
        return solution;
    }

    public Category getCategory() {
        return category;
    }

    public List<String> getAnswers() {
        return answers;
    }
}

