package de.hda.fbi.db2.stud.entity;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="CATEGORY")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int cid;
    private String name;

    @OneToMany(targetEntity = Question.class, mappedBy = "category") //One Category has many Questions
    private List<Question> questions = new ArrayList<>();

    public Category() {
    }

    public Category(String name) { this.name = name; }

    public List<Question> getQuestions() {
        return this.questions;
    }

    public String getName() {
        return this.name;
    }

    public void addQuestion(Question q) {
        questions.add(q);
    }

    public int questionCount() {
        return questions.size();
    }
}

//unique constraint !!!!!!!!!!!!!!!!!!!!!!