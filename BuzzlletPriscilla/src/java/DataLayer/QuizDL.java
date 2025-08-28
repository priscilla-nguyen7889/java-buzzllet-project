/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DataLayer;

import BusinessLayer.Quiz;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.ejb.Stateless;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.servlet.http.HttpSession;

/**
 *
 * @author prisc
 */
@Stateless
public class QuizDL {
    private static Connection conn;
    @Inject 
    private Quiz q;
    
    public QuizDL(){
        conn = ConnectionFactory.GetConnection();
    }

    public static boolean InsertQuiz(Quiz q){
        String sqlStatement = "INSERT INTO quiz (title, user_id ) VALUES (?, ?)";
        PreparedStatement ps;
        try {
            ps = conn.prepareStatement(sqlStatement);
            
           HttpSession session = (HttpSession)FacesContext.getCurrentInstance().getExternalContext().getSession(true);
           int user_id = (int) session.getAttribute("user_id");
           ps.setString(1, q.getTitle());
           
           ps.setInt(2, user_id);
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
    public static ArrayList<Quiz> FetchAllQuizzes(){
        String sqlStatement = "SELECT quiz_id, title, date_created, user_id FROM quiz";
        
        PreparedStatement ps;
        try {
            ps = conn.prepareStatement(sqlStatement, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ArrayList<Quiz> quizzes = new ArrayList<Quiz>();
            ResultSet rs = ps.executeQuery();
            rs.first();
            
            do {
                Quiz newQuiz = new Quiz(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getInt(4));
               
                quizzes.add(newQuiz);
            } while (rs.next());
            
            return quizzes;
        } catch (SQLException ex) {
            System.out.println("Error executing query! " + ex.getMessage());  
            return null;
        }
            
    } 
    public Quiz FetchQuizById(int quiz_id) {
        String sqlStatement = "SELECT quiz_id, title, date_created, user_id FROM quiz WHERE quiz_id = ?";
        PreparedStatement ps;
        try {
            
            ps = QuizDL.conn.prepareStatement(sqlStatement, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ps.setInt(1, quiz_id);          
            
            ResultSet rs = ps.executeQuery();
            rs.first();
                       
            Quiz newQuiz = new Quiz(rs.getInt("quiz_id"), rs.getString("title"), rs.getString("date_created"), rs.getInt("user_id"));
            return newQuiz;
        } catch (SQLException ex) {
            System.out.println("Error executing query! " + ex.getMessage());  
            return null;
        }        
    }
    public Quiz FetchQuizByTitle(String title) {
        String sqlStatement = "SELECT quiz_id, title, date_created, user_id FROM quiz WHERE title = ?";
        PreparedStatement ps;
        try {
            
            ps = QuizDL.conn.prepareStatement(sqlStatement, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ps.setString(1, title);           
            
            ResultSet rs = ps.executeQuery();
            rs.first();
           
            Quiz newQuiz = new Quiz(rs.getInt("quiz_id"), rs.getString("title"), rs.getString("date_created"), rs.getInt("user_id"));
            return newQuiz;
        } catch (SQLException ex) {
            System.out.println("Error executing query! " + ex.getMessage());  
            return null;
        }        
    }
    public static ArrayList<Quiz> FetchQuizzesByUserIdSess(){
        HttpSession session = (HttpSession)FacesContext.getCurrentInstance().getExternalContext().getSession(true);
           int user_idSess = (int) session.getAttribute("user_id");
        String sqlStatement = "SELECT quiz_id, title, date_created, user_id FROM quiz WHERE user_id = ?";
        
        PreparedStatement ps;
        try {
            ps = conn.prepareStatement(sqlStatement, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ArrayList<Quiz> quizzes = new ArrayList<Quiz>();
            ps.setInt(1, user_idSess);
            ResultSet rs = ps.executeQuery();
            rs.first();
            
            do {
                Quiz newQuiz = new Quiz(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getInt(4));
               
                quizzes.add(newQuiz);
            } while (rs.next());
            
            return quizzes;
        } catch (SQLException ex) {
            System.out.println("Error executing query! " + ex.getMessage());  
            return null;
        }
            
    } 
}
