package service;
import dao.OrderDAO;
import model.OrderItems;

import java.util.*;
public class OrderService {
	private OrderDAO order=new OrderDAO();
	private InventoryService service=new InventoryService();
	
	public void placeOrder(List<OrderItems> items) {
		double total=0;
		// to get The total amount
		for(OrderItems item: items) {
			total=total+item.getQuantity()*item.getPrice();
		}
		// to generate order Id
		int orderId=order.createOrder(total);
		
		// reduce the items in stock
		for(OrderItems item: items) {
			service.reduceStocks(item.getId(),item.getQuantity());
		}
		order.addOrderItems(orderId, items);
		
		System.out.println(orderId);
		
	}
}
