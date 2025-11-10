
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author mac
 */
public class StudentDAO {
    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
    
    public List<Student> getAllStudent(){
        List<Student> list = new ArrayList<>();
        String query = "Select * from student";
        try{
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/web_lab4","root","root");
            ps = conn.prepareStatement (query);
            rs = ps.executeQuery();
            while (rs.next()){
                list.add(new Student(rs.getInt(1),
                      rs.getString(2)));
                      
                
            }
        }
        catch (Exception e){
            
        }
        return list;
    }
    public void deleteStudent(String id){
        String query ="delete from student where StudentID =?";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/web_lab4","root","root");
            ps = conn.prepareStatement (query);
            ps.setString(1, id);
            ps.executeUpdate();

        } catch (Exception e){
            
        }
    
}
    public void insertStudent (String id, String name){
        String query ="insert into student values(?,?)";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/web_lab4","root","root");
            ps = conn.prepareStatement (query);
            ps.setString(1, id);
            ps.setString(2, name);
            ps.executeUpdate();

        } catch (Exception e){
            
        }
    }
    
    public Student getStudentByID(String id){
        String query ="select * from student where Studentid = ?";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/web_lab4","root","root");
            ps = conn.prepareStatement (query);
            ps.setString(1, id);
            rs = ps.executeQuery();
            while (rs.next()){
                return new Student(rs.getInt(1), rs.getString(2));
            }

        } catch (Exception e){
            
        }
        
        
        return null;
    }
    
    public void updateStudent(String id, String name){
        String query ="update student set StudentName=? where StudentID=?";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/web_lab4","root","root");
            ps = conn.prepareStatement (query);
            ps.setString(1, name);
            ps.setString(2, id);
            ps.executeUpdate();
            

        } catch (Exception e){
            
        }
    }
    
}
