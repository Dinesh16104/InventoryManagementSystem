package dao;
import java.sql.*;
import util.DataBaseConnection;
import model.Product;
import java.util.*;
public class ProductDAO {
	
	public void addProducts(Product p) {
		String query="insert into products(p_name,price,supplier_id) values(?,?,?)";
		try {
			Connection con=DataBaseConnection.connectDB();
			PreparedStatement pst=con.prepareStatement(query);
			pst.setString(1, p.getp_name());
			pst.setDouble(2, p.getPrice());
			pst.setInt(3, p.getSupplierId());
			
			System.out.println(pst.executeUpdate());
		}
		catch (Exception e) {
			throw new RuntimeException(e);
		}
	}
	
	public void listAllProducts() {
		String query="select * from products";
		try {
			Connection con=DataBaseConnection.connectDB();
			Statement st=con.createStatement();
			ResultSet res=st.executeQuery(query);
			while(res.next()) {
				System.out.println(res.getInt(1));
				System.out.println(res.getString(2));
				System.out.println(res.getDouble(3));
				System.out.println(res.getInt(4));
			}
			
		}
		catch(Exception e){
			throw new  RuntimeException(e);
		}
	}
}
