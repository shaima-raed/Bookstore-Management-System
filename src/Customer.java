package bookstore;
import java.util.*;

public class Customer {
	private String name;
	private String email;
	private String address;
	private ArrayList<Order> orderHistory;
	
	 public Customer(String name,String email, String address) {
		 this.name= name;
		 this.email= email;
		 this.address= address;	 
		 this.orderHistory = new ArrayList<>();
	 }
	 
	 public void placeOrder(Order order) {
	        orderHistory.add(order);
	    }
	 
	    public List<Order> getOrderHistory() {
	        return orderHistory;
	    }
	 
	public String getName() {
		return name;
	}
	 
	public String getEmail() {
		return email;
		
	}
	 
	public String getAddress() {
		return address;
		
	}
	public void  setName(String name) {
		this.name= name;
	}
	
	public void  setEmail(String email) {
		this.email= email;
	} 
	
	public void  setAddress(String address) {
		this.address= address;
	}
	
}
