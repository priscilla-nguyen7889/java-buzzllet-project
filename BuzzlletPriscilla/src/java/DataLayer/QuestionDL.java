/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DataLayer;

import BusinessLayer.Question;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Map;
import javax.ejb.Stateless;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.servlet.http.HttpSession;


/**
 *
 * @author prisc
 */
@Stateless
public class QuestionDL {
     private static Connection conn;
    @Inject 
    private Question quest;
    
    
    public QuestionDL(){
        conn = ConnectionFactory.GetConnection();
    }
    public static String action(){//https://mkyong.com/jsf2/how-to-pass-new-hidden-value-to-backing-bean-in-jsf/
	   String strquizId = FacesContext.getCurrentInstance().
		getExternalContext().getRequestParameterMap().get("hiddenQuizId");
           return strquizId;
	}
     public static boolean InsertQuestion(Question quest){
        
        String sqlStatement = "INSERT INTO question (question, answer, quiz_id ) VALUES (?, ?, ?)";
        PreparedStatement ps;
        try {
            ps = conn.prepareStatement(sqlStatement);
            String strquiz_id = action();
            int quiz_id = Integer.parseInt(strquiz_id);
       

           ps.setString(1,quest.getQuestion());
           ps.setString(2,quest.getAnswer());
           ps.setInt(3, quiz_id);
            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                return true;
            }
        } catch (SQLException ex) {
            System.out.println("Error executing query! " + ex.getMessage());  
            return false;
        }
        return false;
}
    
    public static ArrayList<Question> FetchAllQuestions(){
        String sqlStatement = "SELECT question_id, question, answer, quiz_id, date_created FROM question";
        PreparedStatement ps;
        try {
            ps = conn.prepareStatement(sqlStatement, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ArrayList<Question> questions = new ArrayList<Question>();
            ResultSet rs = ps.executeQuery();
            rs.first();
            
            do {
                Question newQuestion = new Question(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getInt(4), rs.getString(5));
             
                questions.add(newQuestion);
            } while (rs.next());
            
            return questions;
        } catch (SQLException ex) {
            System.out.println("Error executing query! " + ex.getMessage());  
            return null;
        }
            
    }
    public Question FetchQuestionById(int question_id) {
        String sqlStatement = "SELECT question_id, question, answer, quiz_id, date_created FROM question WHERE question_id = ?";
        PreparedStatement ps;
        try {
            ps = QuestionDL.conn.prepareStatement(sqlStatement, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ps.setInt(1, question_id);
            
            ResultSet rs = ps.executeQuery();
            rs.first();
            
            Question newQuiz = new Question(rs.getInt("question_id"), rs.getString("question"), rs.getString("answer"), rs.getInt("quiz_id"), rs.getString("date_created"));
            return newQuiz;
        } catch (SQLException ex) {
            System.out.println("Error executing query! " + ex.getMessage());  
            return null;
        }        
    }
     public Question FetchQuestionByQuestion(String question) {
        String sqlStatement = "SELECT question_id, question, answer, quiz_id, date_created FROM question WHERE question = ?";
        PreparedStatement ps;
        try {
            ps = QuestionDL.conn.prepareStatement(sqlStatement, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ps.setString(1, question);
            
            ResultSet rs = ps.executeQuery();
            rs.first();
            
            Question newQuestion = new Question(rs.getInt("question_id"), rs.getString("question"), rs.getString("answer"), rs.getInt("quiz_id"), rs.getString("date_created"));
            return newQuestion;
        } catch (SQLException ex) {
            System.out.println("Error executing query! " + ex.getMessage());  
            return null;
        }        
    }
     public static ArrayList<Question> FetchQuestionByQuizIdSelected(int quiz_id){

        String sqlStatement = "SELECT question_id, question, answer, quiz_id, date_created FROM question WHERE quiz_id = ?";
        
        PreparedStatement ps;
        try {
            ps = conn.prepareStatement(sqlStatement, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ArrayList<Question> questions = new ArrayList<Question>();

            ps.setInt(1, quiz_id);
            ResultSet rs = ps.executeQuery();
            rs.first();
            
            do {
              
              Question newQuestion = new Question(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getInt(4), rs.getString(5));
                questions.add(newQuestion);
            } while (rs.next());
            
            return questions;
        } catch (SQLException ex) {
            System.out.println("Error executing query! " + ex.getMessage());  
            return null;
        }
            
    } 
    
}
