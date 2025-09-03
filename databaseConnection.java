package ourap;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author DR Eminem
 */
public class databaseConnection {
    //C:\Program Files\Java\jdk-20\lib
    final static String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
    final static String DB_URL= "jdbc:mysql://Mysql@127.0.0.1:3306/student";
    
    final static String USER = "root";
    final static String PASS = "Andrew@mysql";
     
     public static Connection connection(){
         try{
         Class.forName(JDBC_DRIVER);
         
         Connection conn = DriverManager.getConnection(DB_URL,USER,PASS);
                 
        return conn;  
         }catch(ClassNotFoundException | SQLException e){
         JOptionPane.showMessageDialog(null,e);
         return null;
         }
         
     }
}
