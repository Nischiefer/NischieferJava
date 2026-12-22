package database;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TestJDBC {
	public static void main(String[] args) throws ClassNotFoundException,SQLException{
		//Register Driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		//get Connection(url,un,psw)
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/nisjava_db","root","$NisDB$1");
		
		//---------------------insert sql------------------
//		//1. Write sql
//		
//		String sql = "insert into students(username,password)values('Messi','GOAT10')";
//		
//		//2. Create Statements
//		
//		Statement stm = con.createStatement();
//		
//		//3. Execute Query
//		stm.execute(sql);
//		
//		//4. close db
//		con.close();
//		
//		System.out.println("Success");
		
		
		// ------------------delete sql------------
//		String sql = "delete from students where id =4";
//		Statement stm = con.createStatement();
//		stm.execute(sql);
//		
//		con.close();
//		System.out.println("delete Successful");
		
//		//---------update sql----------
//		int id=1;
//		String sql = "update students set password = 'mypass' where id =  '"+id+"'   ";
//		Statement stm = con.createStatement();
//		stm.execute(sql);
//		System.out.println("update successful");
		
		
//		-------------Select sql---------------
		String sql = "select * from students";
		Statement stm = con.createStatement();
		
		ResultSet rs = stm.executeQuery(sql);
		
		while(rs.next()) {
			System.out.println("id = " + rs.getInt("id"));
			System.out.println("UN = "+ rs.getString("username"));
			System.out.println("-----------------");
		}
		
		
	}
}
 