package nceh.crud;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import nceh.utilities.MySqlConnections;

public class ExamPortal implements Examinterface {
	static ExamPortal ep=new ExamPortal();
	static Scanner sc =new Scanner(System.in);
	public static void main(String[] args) throws ClassNotFoundException, SQLException 
	{
		while(true)
		{
			System.out.println("\n 1.Add ");
			System.out.println("\n 2.Delete ");
			System.out.println("\n 3.Search ");
			System.out.println("\n 4.Get Results");
			System.out.println("\n 5.update");
			System.out.println("\n 6.display");
			System.out.println("\n 7.Exit ");
			System.out.println("Enter your choice");
			int ch=sc.nextInt();
			sc.nextLine();
			switch(ch)
			{
			case 1:{
				ep.addExamDetails();
				break;
			}
			case 2:{
				ep.deletestd();
				break;
			}
			case 3:{
				
				ep.search();
				break;
			}
			case 4:{
				ep.getResults();
				break;
			}
			case 5:{
				ep.updatestd();
				break;
			}
			case 6:{
				ep.displaystd();
				break;
			}
			case 7:{
				System.exit(0);
				break;
			}
			default:{
				throw new IllegalArgumentException();
			}
			
			}

		}
	}


	
	public void addExamDetails() throws SQLException, ClassNotFoundException
	{
		Connection con=MySqlConnections.getConnection();
		String sqlinsert="insert into exam values(?,?,?,?,?)";
		System.out.println("Enter the student ExamId");
    	int examid=sc.nextInt();
    	System.out.println("Enter the student USN");
    	String usn=sc.next();
    	System.out.println("Enter the marks in JAVA");
    	int marks1=sc.nextInt();
    	System.out.println("Enter the marks in PYTHON");
    	int marks2=sc.nextInt();
    	System.out.println(" total marks ");
    	int total=marks1+marks2;
    	PreparedStatement st=con.prepareStatement(sqlinsert);
    	st.setInt(1,examid); 	
    	st.setString(2,usn);
    	st.setInt(3,marks1);
    	st.setInt(4,marks2);
    	st.setInt(5,total);
    	st.executeUpdate();
		
	}
	
	public void getResults() throws ClassNotFoundException, SQLException {
		Connection conn=MySqlConnections.getConnection();
		String sql="select * from exam where usn=?";
		System.out.println("Enter student usn");
		String usn=sc.next();
		PreparedStatement st=conn.prepareStatement(sql);
		st.setString(1, usn);
		ResultSet res=st.executeQuery();
		while(res.next())
		{
			int examid=res.getInt(1);
			String usn1 =res.getString(2);
			int java=res.getInt(3);
			int python=res.getInt(4);
			int total=java+python;
			System.out.println("Exam Id\n"+examid+"USN\n"+usn1 +"Java\n"+java+"Python\n"+python+"Total\n"+total);
			
		}
		
	}
	@Override
	public void search() throws ClassNotFoundException, SQLException {
			Connection conn=MySqlConnections.getConnection();
			String sql="select * from exam where usn=?";
			System.out.println("Enter the usn to be searched");
			String usn=sc.next();
	    	PreparedStatement st=conn.prepareStatement(sql);
	    	st.setString(1, usn);
	    	ResultSet rs= st.executeQuery();
	    	if(rs.next()) {
	    		System.out.println("Usn exists");
	    		
	    	}
	    	else {
	    		System.out.println("usn doesnt exists");
	    	
		}
	    	rs.close();
	    	st.close();

	}
	@Override
	public void deletestd() throws ClassNotFoundException, SQLException {
		Connection conn=MySqlConnections.getConnection();
		System.out.println("eneter the usn to be deleted");
		String usn=sc.nextLine();
		String sql="delete from  exam where usn=?";
    	PreparedStatement st=conn.prepareStatement(sql);
    	st.setString(1, usn);
    	int rowsAffected=st.executeUpdate();
    	if(rowsAffected>0) {
    		System.out.println(usn+"Deleted successfully");
    	}
    	else {
    		System.out.println("no usn found with usn"+usn);
    	}

	}
	@Override
	public void updatestd() throws ClassNotFoundException, SQLException {
		Connection conn=MySqlConnections.getConnection();
		String Sql = "UPDATE exam SET usn = ?, marks1 = ?, marks2 = ? WHERE examid = ?";
		System.out.print("Enter the exam id to update: ");
		int examid = sc.nextInt();
		System.out.print("Enter new usn: ");
        String usn = sc.next();
		System.out.print("Enter new Java marks: ");
        int marks1 = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter new Python marks: ");
        int marks2 = sc.nextInt();
	    PreparedStatement st = conn.prepareStatement(Sql);
	    st.setString(1, usn);
        st.setInt(2, marks1);
        st.setInt(3, marks2);
		st.setInt(4, examid);
		int rowsAffected=st.executeUpdate();
		if(rowsAffected>0) {
    		System.out.println("updated successfully");
    	}
    	else {
    		System.out.println("no usn found with usn"+examid);
    	}
		        } 

	public void displaystd() throws ClassNotFoundException, SQLException {
		Connection conn=MySqlConnections.getConnection();
		String Sql = "SELECT * FROM exam";
	    PreparedStatement st = conn.prepareStatement(Sql);
		ResultSet rs = st.executeQuery();
		while(rs.next()) {
			System.out.println(rs.getInt(1)+"  "+rs.getString(2)+"  "+rs.getInt(3)+"  "+rs.getInt(4)+"  "+rs.getInt(3));
		}
		System.out.println();


		
	}
	
}



		
		
	

