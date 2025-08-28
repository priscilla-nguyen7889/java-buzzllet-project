/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package BackingBeans;

import BusinessLayer.User;
import DataLayer.UserDL;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import java.io.Serializable;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.servlet.http.HttpSession;

/**
 *
 * @author prisc
 */
@Named(value = "userBackingBean")
@SessionScoped
public class UserBackingBean implements Serializable {
    @Inject
    private User u;
    @Inject 
    private UserDL udl;
    private String message;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public User getU() {
        return u;
    }

    public void setU(User u) {
        this.u = u;
    }
 
    public UserBackingBean() {
    }
    
    public String validate(){
        if(udl.isValidate(u)){

            HttpSession session = (HttpSession)FacesContext.getCurrentInstance().getExternalContext().getSession(true);
            int user_id = GetUserId(u.getUser_name());
            session.setAttribute("user_id", user_id);

            return "CreateQuiz.xhtml?faces-redirect=true";

        }
        else{
            message = "Log In FAILED! Please check your username and password!";
            return "index.xhtml?faces-redirect=true";
        } 
            
    }
    public boolean AddUser(String user_name, String password) throws Exception {
        try {
            if (udl.FetchUserByUserName(user_name) == null) {
                if (udl.InsertUser(user_name, password)) {
                    message = "Registration Successful!";
                    return true;
                }
                else {
                    message = "Registration FAILED!";
                    return false;
                }
            }
            else return false;
        } catch (Exception ex) {
            System.out.println("Error adding an user to the database! " + ex.getMessage());
            return false;
        }
        
    }//end AddUser
    public User GetUser(String user_name){
        try {
            return udl.FetchUserByUserName(user_name);
        } catch (Exception ex) {
            System.out.println("Error getting an user from the database! " + ex.getMessage());
            return null;
        }
    }
    public int GetUserId(String user_name){
        try {
            return udl.FetchUserByUserName(user_name).getUser_id();
        } catch (Exception ex) {
            System.out.println("Error getting an user from the database! " + ex.getMessage());
            return 0;
        }
    }
        public String getUserNameByUserId(int user_Id) {
        try {
            return udl.getUserByUserId(user_Id).getUser_name();
        } catch (Exception ex) {
            System.out.println("Error getting a user from the database! " + ex.getMessage());
            return null;
        }
    }
}
