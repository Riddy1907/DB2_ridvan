package de.hda.fbi.db2.stud.impl;

import de.hda.fbi.db2.api.Lab01Data;
import de.hda.fbi.db2.stud.entity.Category;
import de.hda.fbi.db2.stud.entity.Question;

import java.util.*;


public class Lab01Impl extends Lab01Data {

    private List<Category> categories = new ArrayList<>();

    @Override
    public List<Object> getQuestions() {
        ArrayList<Question> questions = new ArrayList<>();
        categories.forEach(c -> questions.addAll(c.getQuestions()));
        return new ArrayList<>(questions);
    }

    @Override
    public List<Object> getCategories() {
        return new ArrayList<>(categories);
    }

    @Override
    public void loadCsvFile(List<String[]> additionalCsvLines) {
        Map<String, Category> tmp = new HashMap<String, Category>();
        additionalCsvLines.remove(0);

        for (String[] line : additionalCsvLines) { //line validity check
                int qid = Integer.parseInt(line[0]);
                String q = line[1];

                Category cat = null;
                if(tmp.containsKey(line[7])) {
                    cat = tmp.get(line[7]);
                } else {
                    cat = new Category(line[7]);
                    tmp.put(line[7], cat);
                    categories.add(cat);
                }

                //Category cat = this.getCategory(line[7]);
                int answerNumber = Integer.parseInt(line[6]);
                List<String> answerStrings = Arrays.asList(line[2], line[3], line[4], line[5]);

                Question qa = new Question(cat, qid, q, answerStrings, answerNumber);
                cat.addQuestion(qa);
                qa.print();

        }
        //Testausgaben
        System.out.println("Amount Questions: " + getQuestionTotal());
        System.out.println("Amount Categories: " + categories.size());


    }

    private int getQuestionTotal() {
        int qc = 0;
        for (Category c : categories) {
            qc += c.questionCount();
        }
        return qc;
    }
}