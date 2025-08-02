
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public class ConexionBD {
    Connection con;
    
   public Connection getconectar (){
       try {
           String BD = "jdbc:mysql://localhost:3306/proyecto?serverTimezone=UTC";
           con = DriverManager.getConnection(BD,"root","");
           return con;
       } catch (SQLException e) {
           System.out.println(e.toString());
       }
           
           return null;
       }
       }
       
       
   
   

