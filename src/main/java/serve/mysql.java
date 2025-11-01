package serve;

import java.sql.Connection;
import java.sql.DriverManager;

public class mysql {
	public static Connection getConnection()
	{
		Connection way=null;
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			way=DriverManager.getConnection("jdbc:mysql://localhost/servelet","root","Sivamsd@1611");
			
		}
		catch(Exception hj)
		{
			System.out.println(hj);
		}
		return way;
	}

}
