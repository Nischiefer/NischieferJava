package database;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TestJDBC {
	public static void main(String[] args) throws ClassNotFoundException,SQLException{
		//Register Driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		//get Connection(url,un,psw)
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/nisjava_db","root","$NisDB$1");
		
		//---------------------insert sql------------------
		//1. Write sql
		
		String sql = "insert into students(username,password)values('Messi','GOAT10')";
		
		//2. Create Statements
		
		Statement stm = con.createStatement();
		
		//3. Execute Query
		stm.execute(sql);
		
		//4. close db
		con.close();
		
		System.out.println("Success");
		
		
	}
}
 