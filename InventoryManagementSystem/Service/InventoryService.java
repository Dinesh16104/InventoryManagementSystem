package service;
import java.util.*;
import java.sql.*;
import dao.InventoryDAO;
public class InventoryService {
	
	InventoryDAO dao=new InventoryDAO();
	public void reduceStocks(int product_id,int quantity) {
		
		int currentQuantity=dao.GetStocks(product_id);
		
		if(currentQuantity<quantity) {
			System.out.println("Insufficient Stock....");
		}
		
		dao.UpdateStocks(product_id, currentQuantity-quantity);
		
		if(currentQuantity-quantity<5) {
			System.out.println("Low Stock in Inventory");
		}
	}
	
}
