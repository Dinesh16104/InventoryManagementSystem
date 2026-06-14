package dao;
import java.sql.*;
import util.DataBaseConnection;
public class InventoryDAO {
	public int GetStocks(int id) {
		String query="select quantity from inventory where product_id=?";
		try {
			Connection con=DataBaseConnection.connectDB();
			PreparedStatement pst=con.prepareStatement(query);
			pst.setInt(1, id);
			ResultSet res=pst.executeQuery();
			if(res.next()) {
				return res.getInt(1);
			}
		}
		catch(Exception e) {
			throw new RuntimeException(e);
		}
		return -1;
	}
	public void UpdateStocks(int id,int newQty) {
		String query="update inventory set quantity=? where product_id=?";
		try {
			Connection con=DataBaseConnection.connectDB();
			PreparedStatement pst=con.prepareStatement(query);
			pst.setInt(1, newQty);
			pst.setInt(2, id);
			
			int r=pst.executeUpdate();
			if(r==1) {
				System.out.println("Stock "+id+" Updated Successfully...");
			}
		}
		catch(Exception e) {
			throw new RuntimeException(e);
		}
	}
}
