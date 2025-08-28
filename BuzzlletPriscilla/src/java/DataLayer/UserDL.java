/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DataLayer;

import BusinessLayer.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.ejb.Stateless;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.servlet.http.HttpSession;

/**
 *
 * @author prisc
 */
@Stateless
public class UserDL{
    private static Connection conn;
    @Inject 
    private User u;
    
    public UserDL(){
        conn = ConnectionFactory.GetConnection();
    }

    public static boolean isValidate(User u){
        String sql = "SELECT user_id, user_name,password, date_created FROM user WHERE user_name = ? AND password = ?";
        PreparedStatement ps;
        try {
            ps = conn.prepareStatement(sql, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ps.setString(1, u.getUser_name());
            ps.setString(2, u.getPassword());
            ResultSet rs = ps.executeQuery();
             
            if(rs.first()){
                return true;
            }
        }catch (SQLException ex) {
            System.out.println("Error executing query! " + ex.getMessage());  
        }
           return false;
    }
    
    public boolean InsertUser(String user_name, String password) {
        String sqlStatement = "INSERT INTO user (user_name, password) VALUES (?, ?)";
        PreparedStatement ps;
        try {
            ps = UserDL.conn.prepareStatement(sqlStatement, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ps.setString(1, user_name);
            ps.setString(2, password);

            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                return true;
            }
        } catch (SQLException ex) {
            System.out.println("Error executing query! " + ex.getMessage());  
            return false;
        }
       
        return false;
    }//end InsertUser
    
    public User FetchUserByUserName(String userName) {
        String sqlStatement = "SELECT user_id, user_name, password, date_created FROM user WHERE user_name = ?";
        PreparedStatement ps;
        try {
            ps = UserDL.conn.prepareStatement(sqlStatement, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ps.setString(1, userName);
            
            ResultSet rs = ps.executeQuery();
            rs.first();
       
            User newUser = new User(rs.getInt("user_id"), rs.getString("user_name"), rs.getString("password"),  rs.getString("date_created"));
            return newUser;
        } catch (SQLException ex) {
            System.out.println("Error executing query! " + ex.getMessage());  
            return null;
        }        
    }//end FetchUserByUserName
    public User getUserByUserId(int userId) {
        String sqlStatement = "SELECT user_id, user_name, password, date_created FROM user WHERE user_id = ?";
        PreparedStatement ps;
        try {
            ps = UserDL.conn.prepareStatement(sqlStatement, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ps.setInt(1, userId);
            
            ResultSet rs = ps.executeQuery();
            rs.first();
       
            User newUser = new User(rs.getInt("user_id"), rs.getString("user_name"), rs.getString("password"),  rs.getString("date_created"));
            return newUser;
        } catch (SQLException ex) {
            System.out.println("Error executing query! " + ex.getMessage());  
            return null;
        }        
    }
}
