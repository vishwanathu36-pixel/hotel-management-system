
package hotel.management.system;

import java.sql.*;

public class Conn {
    Connection c;
    Statement s;
    Conn(){
        try{
        Class.forName("com.mysql.cj.jdbc.Driver");   
        c = DriverManager.getConnection("jdbc:mysql:///hotelmanagementsystem","root","Vishwa@1234");
        s = c.createStatement();
        }
        catch (Exception e){
        e.printStackTrace();
    }
    }
    public static void main(String[] args){
        new Conn();
        
    }
    
}


//step 1 creating a jar file (Register the driver Class)
//step 2 creating connecction with the databases.
//step 3 create a statement
//step 4 Executing MYSQL queries
//step 5 