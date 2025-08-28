/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DataLayer;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.PreDestroy;
import javax.ejb.Singleton;
import javax.ejb.Stateless;

/**
 *
 * @author prisc
 */
@Stateless
public class ConnectionFactory {
    public static final String username = "root";
    public static final String password = "";
    public static final String dbUrl = "jdbc:mysql://localhost:3306/buzzletdb";
    private static Connection conn;
    public ConnectionFactory() {
        conn = GetConnection();
    }
    public static Connection GetConnection() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.jdbc.Driver");
            conn =  DriverManager.getConnection(dbUrl, username, password);
        }
        catch (SQLException ex) {
            Logger.getLogger(ConnectionFactory.class.getName()).log(Level.SEVERE, null, ex);
        }
        catch (ClassNotFoundException ex) {
            Logger.getLogger(ConnectionFactory.class.getName()).log(Level.SEVERE, null, ex);
        }
        return conn;
    }
     @PreDestroy
    public static void CloseConnection() {
        try {
            System.out.println("Closing connection...");
            conn.close();
        } catch (SQLException ex) {
            System.out.println("Error closing the connection! " + ex.getMessage());
        }
    }
   
}
