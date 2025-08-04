package nceh.crud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;
public class exam 
{
    public static void main( String[] args ) throws ClassNotFoundException, SQLException
    {
    	Scanner sc =new Scanner(System.in);
    	String url= "jdbc:mysql://localhost:3306/nceh";
    	String user="root";
    	String password="sanshaspovar";
    	String pass="sanshaspovar";
    	Class.forName("com.mysql.cj.jdbc.Driver");
    	String sqlinsert="insert into exam(Examid,usn,java,python) values(?,?,?,?)";
    	Connection con=DriverManager.getConnection(url, user, password);
    	System.out.println("connected");
    	System.out.println("Enter the student ExamId");
    	int examid=sc.nextInt();
    	System.out.println("Enter the student USN");
    	String usn=sc.next();
    	System.out.println("Enter the marks in JAVA");
    	int marks1=sc.nextInt();
    	System.out.println("Enter the marks in PYTHON");
    	int marks2=sc.nextInt();
    	System.out.println("Enter the total marks");
    	int total=sc.nextInt();
    	
    	PreparedStatement st=con.prepareStatement(sqlinsert);
    	st.setInt(1,examid); 	
    	st.setString(2,usn);
    	st.setInt(3,marks1);
    	st.setInt(4,marks2);
    	st.executeUpdate();
    }
}
