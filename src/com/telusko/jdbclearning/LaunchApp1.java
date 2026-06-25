package com.telusko.jdbclearning;
import java.sql.*;
public class LaunchApp1 {

	public static void main(String[] args) {
		Connection connect=null;
		Statement statement=null;
		try 
		{
			//Load and Register
			Class.forName("com.mysql.cj.jdbc.Driver");
		
		//Establish the connection
		
		String url="jdbc:mysql://localhost:3306/jdbclearning";
		String user="root";
		String password="@Superman123";
		connect=DriverManager.getConnection(url, user, password);
		
		//creating statement
		statement = connect.createStatement();
		
		/*//1. insert query
		String sql="INSERT INTO studentinfo(id, sname, sage, scity) VALUES(1, 'Tanmay Puri', 20, 'Nabha')";
		int rowAffected=statement.executeUpdate(sql);
		//process the result
		if(rowAffected==0)
		{
			System.out.println("Unable to insert the data");
		}
		else {
			System.out.println("Data inserted successfully!");
		}*/
		
		/*//2. update query
		String sql="UPDATE studentinfo set sage=18 where id=2";
		int rowAffected=statement.executeUpdate(sql);
		if(rowAffected==0) {
			System.out.println("updation failed");
		}
		else {
			System.out.println("update successfull");
		}*/
		
		/*//3. retrieval query
		String sql="SELECT * FROM studentinfo";
		ResultSet rs=statement.executeQuery(sql);
		
		while(rs.next()){//checks if true
			//rs.getInt(1);
			//System.out.println(rs.getInt(1)+" "+rs.getString(2)+ " "+rs.getInt(3)+" "+rs.getString(4));//retrieves info from column 1,2,3,4
			
			//OR
			
			//System.out.println(rs.getInt("id")+" "+rs.getString("sname")+ " "+rs.getInt("sage")+" "+rs.getString("scity"));
		}*/
		
		/*//4. delete query
		String sql="DELETE FROM studentinfo where id=1";
		int rowsAffected=statement.executeUpdate(sql);
		if(rowsAffected==0) {
			System.out.println("Failed to delete the record");
		}
		else {
			System.out.println("Record deleted successfully");
		}
	}*/
		catch (ClassNotFoundException e) 
		{
			e.printStackTrace();
		}
		}
		
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		
		finally
		{
			//close the resources
			try 
			{
				statement.close();
				connect.close();
			}
			
			catch (SQLException e) 
			{
				e.printStackTrace();
			}
			
		}
	}
}