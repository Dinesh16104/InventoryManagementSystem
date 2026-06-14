package model;
import java.util.*;
public class Product {
	private int id;
	private String product_name;
	private double price;
	private int supplier_id;
	
	public Product(int id,String product_name,double price,int supplier_id){
		this.id=id;
		this.product_name=product_name;
		this.price=price;
		this.supplier_id=supplier_id;
	}
	
	public Product(String product_name,double price,int supplier_id){
		this.product_name=product_name;
		this.price=price;
		this.supplier_id=supplier_id;
	}
	
	public int getP_id() {
		return id;
	}
	public String getp_name() {
		return product_name;
	}
	public double getPrice() {
		return price;
	}
	public int getSupplierId() {
		return supplier_id;
	}
	
}
