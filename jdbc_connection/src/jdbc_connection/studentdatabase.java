package jdbc_connection;

import java.sql.*;
public class studentdatabase {
	public static void main(String[]args) {
		try {
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcconnection","root","Kishore@19");
			Statement stmt=con.createStatement();
			ResultSet rs=stmt.executeQuery("Select * from employee_db");
			while(rs.next()) { 
				System.out.println (rs.getString(1)+"\t"+rs.getString(2));
			}
			}
		catch(Exception e) {
			System.out.println(e.toString());

		}
	}

}

