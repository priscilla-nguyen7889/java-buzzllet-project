/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package BackingBeans;

import BusinessLayer.Question;
import BusinessLayer.Result;
import DataLayer.QuestionDL;
import static DataLayer.QuestionDL.action;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import java.io.Serializable;
import java.sql.Array;
import java.util.ArrayList;
import java.util.Map;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.servlet.http.HttpSession;

/**
 *
 * @author prisc
 */
@Named(value = "questionBackingBean")
@SessionScoped
public class QuestionBackingBean implements Serializable {
    @Inject
    private Question quest;
    
    private Result result;

    @Inject 
    private QuestionDL questdl;
    
    private ArrayList<String> questions;
    private ArrayList<Result> results = new ArrayList<Result>();
    private String message;
    private String answerFromUser;

    public Result getResult() {
        return result;
    }

    public void setResult(Result result) {
        this.result = result;
    }

    public ArrayList<Result> getResults() {
        return results;
    }

    public void setResults(ArrayList<Result> results) {
        this.results = results;
    }

    public String getAnswerFromUser() {
        return answerFromUser;
    }

    public void setAnswerFromUser(String answerFromUser) {
        this.answerFromUser = answerFromUser;
    }
    
    public Question getQuest() {
        return quest;
    }

    public void setQuest(Question quest) {
        this.quest = quest;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
    
    public ArrayList<String> getQuestions() {
        return questions;
    }

    public void setQuestions(ArrayList<String> questions) {
        this.questions = questions;
    }

    public QuestionBackingBean() {
    }

    public String AddQuestion(){
        try {

            String strquiz_id = action();
            int quiz_id = Integer.parseInt(strquiz_id);
           if (questdl.InsertQuestion(quest)) {
                  message = "Question successful added!"; 
                  quest.setQuestion("");
                  quest.setAnswer("");
                  return "CreateQuestion.xhtml?faces-redirect=true quiz_id="+ quiz_id;
                    
                }
                else {
                    message = "Question CANNOT added! Please try again";
                    quest.setQuestion("");
                    quest.setAnswer("");
                    return "CreateQuestion.xhtml?faces-redirect=true";
           
           }
            
            
        } catch (Exception ex) {
            System.out.println("Error adding a question to the database! " + ex.getMessage());
            return "CreateQuestion.xhtml?faces-redirect=true";
        }
    }
    public String action(){
	   String strquizId = FacesContext.getCurrentInstance().
		getExternalContext().getRequestParameterMap().get("hiddenQuizId");
           return strquizId;
	}
    

    public ArrayList<Question> getAllQuestions(){
        try {
            return questdl.FetchAllQuestions();
        } catch (Exception ex) {
            System.out.println("Error getting a question from the database! " + ex.getMessage());
            return null;
        }
    }//end getAllQuestions
    
    public ArrayList<Question> getQuestionsByQuizIdSelected(){

        try {
            int quiz_id = Integer.parseInt(getParaQuiz_id());
            return questdl.FetchQuestionByQuizIdSelected(quiz_id);
        } catch (Exception ex) {
            System.out.println("Error getting list of questions from the database! " + ex.getMessage());
            return null;
        }
    }//end getQuestionsByQuizIdSelected
    public String getNextQuestion(){
        
        ArrayList<Question> questionArray = this.getQuestionsByQuizIdSelected();
        HttpSession session = (HttpSession)FacesContext.getCurrentInstance().getExternalContext().getSession(true);
        if(session.getAttribute("nextQuestionOrder") ==null){
            session.setAttribute("nextQuestionOrder", 0);
            session.setAttribute("nextQuestion", questionArray.get(0));
            session.setAttribute("score", 0);
  
        }
        else{
            int currentOrder = (int) session.getAttribute("nextQuestionOrder");
                        
            if(currentOrder>=0 && currentOrder<questionArray.size()){
                session.setAttribute("nextQuestionOrder", currentOrder+1);
                session.setAttribute("nextQuestion", questionArray.get(currentOrder+1));
             
            }         
        }
            return ((Question) session.getAttribute("nextQuestion")).getQuestion();
    }
    public String navigateNextQuestion(){
       
        return "faces/AnswerQuestion.xhtml?faces-redirect=true";     
    }
    public String navigateResult(){
        
        HttpSession session = (HttpSession)FacesContext.getCurrentInstance().getExternalContext().getSession(true); 
        if(isCorrectAnswer().equalsIgnoreCase("Correct!")){
            
            if(session.getAttribute("score") ==null){
                session.setAttribute("score", 0);
            }
            int score = (int) session.getAttribute("score");
            if(this.getCorrectAnswer().equalsIgnoreCase(this.getUserAnswer())) {
                session.setAttribute("score", score+1);
            }
        }
        
        getResultFromSession();
        
        return "faces/Result.xhtml?faces-redirect=true";     
    }
    public ArrayList<Result> showResults(){
        return results;
    }

    public String getCurrentQuestion(){
        HttpSession session = (HttpSession)FacesContext.getCurrentInstance().getExternalContext().getSession(true);  
        return ((Question) session.getAttribute("nextQuestion")).getQuestion();
    }

    public String getParaQuiz_id(){ //https://stackoverflow.com/questions/39684240/jsf-get-id-from-rest-url-or-rewrite-url
		
		FacesContext fc = FacesContext.getCurrentInstance();
		return getQuizIdParam(fc);

	}
    public String getQuizIdParam(FacesContext fc){
		
	Map<String,String> params = fc.getExternalContext().getRequestParameterMap();
        HttpSession session = (HttpSession)FacesContext.getCurrentInstance().getExternalContext().getSession(true); 
        if(params.get("quiz_id")!=null)
            session.setAttribute("quizId", params.get("quiz_id")); 
	
            return (String) session.getAttribute("quizId");
    }

    public String getCorrectAnswer(){
        HttpSession session = (HttpSession)FacesContext.getCurrentInstance().getExternalContext().getSession(true); 
        String DBAnswer=((Question) session.getAttribute("nextQuestion")).getAnswer();
        return DBAnswer;
    }
    public String isCorrectAnswerYesNo(){
        if(this.getCorrectAnswer().equalsIgnoreCase(this.getUserAnswer())) {
            return "Yes";
        }
        else return "No";
    }
    public String isCorrectAnswer(){
        if(this.getCorrectAnswer().equalsIgnoreCase(this.getUserAnswer())) {
            return "Correct!";
        }
        else return "Incorrect!";
    }
    public String getUserAnswer(){
        HttpSession session = (HttpSession)FacesContext.getCurrentInstance().getExternalContext().getSession(true); 
        session.setAttribute("userAnser", answerFromUser);
            return answerFromUser;
    }
    public void getResultFromSession(){
        HttpSession session = (HttpSession)FacesContext.getCurrentInstance().getExternalContext().getSession(true); 
        Result r = new Result();
        r.setQuestion(((Question) session.getAttribute("nextQuestion")).getQuestion());
        r.setAnswer(((Question) session.getAttribute("nextQuestion")).getAnswer());
        
        r.setUserAnswer(answerFromUser);
        r.setIsCorrect(isCorrectAnswerYesNo());
        results.add(r);
    }
        public int getNumQuestion(){
            ArrayList<Question> questionArray = this.getQuestionsByQuizIdSelected();
            return (questionArray.size());
    }
      public int getScore(){
        HttpSession session = (HttpSession)FacesContext.getCurrentInstance().getExternalContext().getSession(true);  
        if(session.getAttribute("score")==null) {
            session.setAttribute("score", 0);
            return 0;
        }
        return ((int) session.getAttribute("score"));
     
    }
      public String logout() {//https://stackoverflow.com/questions/14184149/how-to-create-access-and-destroy-session-in-jsf-managed-bean
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "index.xhtml?faces-redirect=true";
    }
      public boolean isEndQuiz(){
          HttpSession session = (HttpSession)FacesContext.getCurrentInstance().getExternalContext().getSession(true); 
          int quizNum = (int) session.getAttribute("nextQuestionOrder") +1;
          
          if(getNumQuestion()==quizNum) return true;
          return false;
      }
      public boolean isNext(){
          return !isEndQuiz();
      }

}
