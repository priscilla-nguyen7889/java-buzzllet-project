/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package BusinessLayer;

import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import java.io.Serializable;

/**
 *
 * @author prisc
 */
@Named(value = "question")
@SessionScoped
public class Question implements Serializable {
    private int question_id;
    private String question;
    private String answer;
    private int quiz_id;
    private String date_created;

    public int getQuestion_id() {
        return question_id;
    }

    public void setQuestion_id(int question_id) {
        this.question_id = question_id;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public int getQuiz_id() {
        return quiz_id;
    }

    public void setQuiz_id(int quiz_id) {
        this.quiz_id = quiz_id;
    }

    public String getDate_created() {
        return date_created;
    }

    public void setDate_created(String date_created) {
        this.date_created = date_created;
    }

    public Question(int question_id, String question, String answer, int quiz_id, String date_created) {
        this.question_id = question_id;
        this.question = question;
        this.answer = answer;
        this.quiz_id = quiz_id;
        this.date_created = date_created;
    }
       
    public Question() {
    }
    
}
