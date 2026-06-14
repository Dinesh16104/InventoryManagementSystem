package inventorymanagement;
import model.OrderItems;
import model.*;
import java.util.*;
import dao.*;
import service.OrderService;
public class Main {
	public static void main(String[] args) {
		InventorySystem system=new InventorySystem();
		OrderDAO dao=new OrderDAO();

		List<OrderItems> items=new ArrayList<>();
		Scanner sc=new Scanner(System.in);
        
		while(true) {
			System.out.print("1.Purchase Products\n");
			System.out.print("2.View Order History\n");
			System.out.println("3.Exit");
			
			int n=sc.nextInt();
			
			switch(n) {
			  case 1:
				 System.out.println("Enter the product ID: ");
				 int id=sc.nextInt();
				 System.out.println("Enter the Quantity: ");
				 int quantity=sc.nextInt();
				 System.out.println("Enter the Price of The Product: ");
				 double price=sc.nextDouble();
				 
				 List<OrderItems> list=new ArrayList<>();
				 list.add(new OrderItems(id, quantity, price));
				 
				 system.placeTheOrder(list);
				 break;
				 
			  case 2:
				  dao.viewOrderHistory();
				  break;
			  
			  case 3:
				  System.exit(0);
				  break;
			  default:
				  System.out.println("Not found");
			}
		}
	}

}
