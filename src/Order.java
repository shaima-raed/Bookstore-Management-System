package bookstore;

import java.util.*;
import javax.swing.JOptionPane;
import java.util.UUID;

public class Order {

    private String orderId;
    private List<Book> items;
    private double totalPrice;
    private String shippingStatus;
    
    
    public Order(List<Book> items) {
        this.items = items;
        
        this.orderId = UUID.randomUUID().toString().replace("-", "").substring(0, 8);

        
        this.shippingStatus = "Pending";

        calculateTotalPrice();
    }

    private void calculateTotalPrice() {
        totalPrice = 0.0;
        for (Book book : items) {
            totalPrice += book.getPrice();
        }
    }

    // Update shipping status
    public void updateShippingStatus(String status) {
        if (status.equalsIgnoreCase("Pending") || status.equalsIgnoreCase("Shipped")) {
            this.shippingStatus = status;
        } else {
            JOptionPane.showMessageDialog(null,
                    "Invalid status. Use 'Pending' or 'Shipped'.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

   
    public String getOrderId() {
        return orderId;
    }

    
    public List<Book> getItems() {
        return items;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public String getShippingStatus() {
        return shippingStatus;
    }

    @Override
    public String toString() {
        
    	String result =
                "Order ID: " + orderId + "\n" +
                "Shipping Status: " + shippingStatus + "\n" +
                "Total Price: " + totalPrice + "\n" +
                "Books:\n";

        for (Book book : items) {
            result += book.toString() + "\n";
        }

        return result;

    }
}