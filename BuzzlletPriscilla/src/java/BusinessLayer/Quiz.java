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
@Named(value = "quiz")
@SessionScoped
public class Quiz implements Serializable {
    private int quiz_id;
    private String title;
    private String date_created;
    private int user_id;

    public Quiz(int quiz_id, String title, String date_created, int user_id) {
        this.quiz_id = quiz_id;
        this.title = title;
        this.date_created = date_created;
        this.user_id = user_id;
    }

    public int getQuiz_id() {
        return quiz_id;
    }

    public void setQuiz_id(int quiz_id) {
        this.quiz_id = quiz_id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDate_created() {
        return date_created;
    }

    public void setDate_created(String date_created) {
        this.date_created = date_created;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public Quiz() {
    }
    
}
