package inventorymanagement;
import model.OrderItems;
import model.*;
import dao.*;
import java.util.*;

import dao.ProductDAO;
import service.OrderService;
public class InventorySystem {
	public void placeTheOrder(List<OrderItems> list) {
		
		OrderService services=new OrderService();
//		List<OrderItems> items=new ArrayList<>();
//		items.add(new OrderItems(1,1,49999.56));
//		items.add(new OrderItems(2,1,30000.00));
//		
//		List<OrderItems> items1=new ArrayList<>();
//		items1.add(new OrderItems(3,2,250.50));
//		services.placeOrder(items1);
//		
//		List<OrderItems> items2=new ArrayList<OrderItems>();
		
//		items2.add(new OrderItems(5,1,7000));
		services.placeOrder(list);
		
		
//		Product p=new Product("Washing Machine",30500.50,1); 
//		ProductDAO pDAO=new ProductDAO();
//		pDAO.addProducts(p);

	}
}
