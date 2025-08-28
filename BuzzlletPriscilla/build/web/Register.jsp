<%-- 
    Document   : Register
    Created on : Dec. 10, 2021, 2:57:11 p.m.
    Author     : prisc edit from Nick Taggart
--%>
<%@page import="BackingBeans.UserBackingBean"%>
<%@page import="javax.naming.InitialContext"%>
<%@page import="javax.ejb.EJB"%>
<%@page import="BusinessLayer.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%!
    @EJB UserBackingBean ubl;
%>
<%!
     public void jspInit() {
        try {
            ubl = (UserBackingBean)new InitialContext().lookup("java:module/UserBackingBean");
        }
        catch (Exception ex) {
            //hopefully it never gets here!
        }
    } //end jspInit

%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Buzzlet - Register</title>
        <link rel="stylesheet" href="styles.css" />
    </head>
    <body>
        <h1>Register</h1>
        <%            
        // Display error message if a parameter was sent.
        String err = request.getParameter("err");
        if (err != null)
            out.println("<h2>" + err + "</h2>");
        %>
        <form method="POST" action="RegisterProc"><!--submit to servlet-->
            <div>
                <label for="user">User name: </label>
                <input type="text" name="user_name" maxlength="45" required>
            </div>
            <br/>
            <div>
                <label for="pwd">Password: </label>
                <input type="password" name="password" maxlength="45" required>
            </div>
            <br/>
            <input style="width: 100%" type="submit" name="insert" >
        </form>
        <div>
            <%
                
                if (request.getParameter("result") != null) {
                    if (request.getParameter("result").equals("true")) {
                        out.println(request.getParameter("user_name") + " was registerred successfully!");
                        out.println("Please log in to create a new quiz!");
                        out.println("<a href=\"index.xhtml\"><h2>Log In </h2></a>");
                      
                    }
                    else {
                        out.println(request.getParameter("user") + " could not be added!");
                    }
                }
                
                %>
        </div>
    </body>
</html>