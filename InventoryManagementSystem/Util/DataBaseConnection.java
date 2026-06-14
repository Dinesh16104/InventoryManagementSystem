package util;
import java.sql.*;
import java.util.*;
public class DataBaseConnection {
	private static final String url="jdbc:mysql://localhost:3306/Inventorymanagement";
	private static final String username="root";
	private static final String password="mysql@24";
	
	public static Connection connectDB() {
		try {
			Connection con=DriverManager.getConnection(url, username, password);
		    return con;
		}
	    catch(Exception e) {
	    	throw new RuntimeException(e);
	    }
	}
}
