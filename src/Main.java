package bookstore;

import java.util.*;

public class Main {
    private static Inventory inventory = new Inventory();
    private static ArrayList<Customer> customers = new ArrayList<>();
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("Online Bookstore Management System Menu:");
            System.out.println("1. Add Book");
            System.out.println("2. Search for a Book");
            System.out.println("3. Find a Book by ISBN");
            System.out.println("4. Create Customer and Place Order");
            System.out.println("5. Update Shipping Status");
            System.out.println("6. View Customer Order History");
            System.out.println("0. Exit");
            System.out.print("Choice: ");
            
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Title: "); 
                    String title = input.nextLine();
                    System.out.print("Author: ");
                    String author = input.nextLine();
                    System.out.print("ISBN: ");
                    String isbn = input.nextLine();
                    System.out.print("Price: "); 
                    double price = input.nextDouble();
                    System.out.print("Quantity: ");
                    int qty = input.nextInt();
                    Book newBook = new Book(title, author, isbn, price, qty);
                    inventory.addBook(newBook);
                    System.out.println("Added: " + newBook);
                    break;
                case 2:
                    System.out.print("Query: ");
                    String q = input.nextLine();
                    List<Book> searchResults = inventory.searchBooks(q);
                    for (Book b : searchResults) System.out.println(b);
                    break;
                case 3:
                    System.out.print("ISBN: ");
                    String isbnSearch = input.nextLine();
                    Book found = inventory.findBook(isbnSearch);
                    if (found != null) System.out.println(found);
                    break;
                case 4:
                    System.out.print("Name: "); 
                    String name = input.nextLine();
                    System.out.print("Email: ");
                    String email = input.nextLine();
                    System.out.print("Address: "); 
                    String address = input.nextLine();
                    Customer customer = new Customer(name, email, address);
                    customers.add(customer);

                    List<Book> items = new ArrayList<>();
                    System.out.print("How many books to order? ");
                    int count = input.nextInt();
                    input.nextLine();
                    for (int i = 0; i < count; i++) {
                        System.out.print("Book ISBN: ");
                        Book b = inventory.findBook(input.nextLine());
                        if (b != null) {
                            items.add(b);
                            b.updateQuantity(-1);
                        }
                    }
                    if (!items.isEmpty()) {
                        Order order = new Order(items);
                        customer.placeOrder(order);
                        System.out.println("Order Created:\n" + order);
                    }
                    break;
                case 5:
                    System.out.print("Order ID: ");
                    String id = input.nextLine();
                    System.out.print("Status: ");
                    String status = input.nextLine();
                    for (Customer c : customers) {
                        for (Order o : c.getOrderHistory()) {
                            if (o.getOrderId().equals(id)) {
                                o.updateShippingStatus(status);
                            }
                        }
                    }
                    break;
                case 6:
                    for (Customer c : customers) {
                        System.out.println("History for " + c.getName() + ":");
                        for (Order o : c.getOrderHistory()) System.out.println(o);
                    }
                    break;
            }
        } while (choice != 0);
    }
}