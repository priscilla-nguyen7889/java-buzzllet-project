/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package BackingBeans;

import BusinessLayer.Quiz;
import DataLayer.QuizDL;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import java.io.Serializable;
import java.util.ArrayList;
import javax.ejb.EJB;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.servlet.http.HttpSession;

/**
 *
 * @author prisc
 */
@Named(value = "quizBackingBean")
@SessionScoped
public class QuizBackingBean implements Serializable {

    @Inject
    private Quiz q;
    @Inject 
    private QuizDL qdl;

    private ArrayList<String> quizzes;
    
    private String message;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public ArrayList<String> getQuizzes() {
        return quizzes;
    }

    public void setQuizzes(ArrayList<String> quizzes) {
        this.quizzes = quizzes;
    }

    public Quiz getQ() {
        return q;
    }

    public void setQ(Quiz q) {
        this.q = q;
    }
    
    public QuizBackingBean() {
    }

    public String AddQuiz(){

                
        try {
           if (qdl.InsertQuiz(q)) {
               
                    message = "Quiz created!";
                    q.setTitle("");
                    return "CreateQuiz.xhtml?faces-redirect=true";
                }
                else {
                    message = "Quiz created FAIL!";
                    q.setTitle("");
                    return "CreateQuiz.xhtml?faces-redirect=true";
           }
            
            
        } catch (Exception ex) {
            System.out.println("Error adding a quiz to the database! " + ex.getMessage());
            return "CreateQuiz.xhtml?faces-redirect=true";
        }
    }
    public ArrayList<Quiz> getAllQuizzes(){
        try {
            return qdl.FetchAllQuizzes();
        } catch (Exception ex) {
            System.out.println("Error getting a quiz from the database! " + ex.getMessage());
            return null;
        }
    }//end getAllQuizzes
    public ArrayList<Quiz> getQuizzesByUserIdSess(){
        try {
            return qdl.FetchQuizzesByUserIdSess();
        } catch (Exception ex) {
            System.out.println("Error getting a quiz from the database! " + ex.getMessage());
            return null;
        }
    }//end getQuizzesByUserIdSess
    public String GetQuizTitleById(int quiz_id){
        try {
            return qdl.FetchQuizById(quiz_id).getTitle();
        } catch (Exception ex) {
            System.out.println("Error getting a quiz from the database! " + ex.getMessage());
            return null;
        }
    }
   
    public String navigateToCreateQuestion(int quizId){

        FacesContext fc = FacesContext.getCurrentInstance();

        return "CreateQuestion.xhtml?faces-redirect=true";
    }
    public String navigateToAnswerQuestion(int quizId){

        FacesContext fc = FacesContext.getCurrentInstance();

        return "faces/AnswerQuestion.xhtml?faces-redirect=true";
    }

}
