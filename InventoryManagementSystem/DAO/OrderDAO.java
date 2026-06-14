package dao;
import java.util.*;
import java.sql.*;
import model.OrderItems;
import util.DataBaseConnection;
public class OrderDAO {
	
	public int createOrder(double total) {
		
		try {
			Connection con=DataBaseConnection.connectDB();
			String query="insert into orders(total) values(?)";
			PreparedStatement pst=con.prepareStatement(query,Statement.RETURN_GENERATED_KEYS);
			pst.setDouble(1,total);
			pst.executeUpdate();
			
			ResultSet rs=pst.getGeneratedKeys();
			if(rs.next()) {
				return rs.getInt(1);
			}
		}
		catch(Exception e) {
			throw new RuntimeException(e);
		}
		return -1;
	}
	public void addOrderItems(int order_id,List<OrderItems> items) {
		try {
			Connection connection=DataBaseConnection.connectDB();
			String query="insert into order_items(order_id,product_id,quantity,price) values(?,?,?,?)";
			PreparedStatement pst=connection.prepareStatement(query);
			
			for(OrderItems item: items) {
				pst.setInt(1, order_id);
				pst.setInt(2, item.getId());
				pst.setInt(3, item.getQuantity());
				pst.setDouble(4, item.getPrice());
				
				pst.addBatch();
			}
			pst.executeBatch();
		}
		catch(Exception e) {
			throw new RuntimeException(e);
		}
	}
	public void viewOrderHistory() {

	    String query = """
	        SELECT o.id, o.total, o.created_at
	        FROM orders o
	        ORDER BY o.created_at DESC
	    """;

	    try(Connection con = DataBaseConnection.connectDB();
	        Statement st = con.createStatement();
	        ResultSet rs = st.executeQuery(query)) {

	        while(rs.next()) {
	            System.out.println(
	                "Order ID: " + rs.getInt("id") +
	                " Total: " + rs.getDouble("total") +
	                " Date: " + rs.getTimestamp("created_at")
	            );
	        }

	    } catch(Exception e) {
	        throw new RuntimeException(e);
	    }
	}
	
}
