package bookstore;

 public class Book {
	
	private String title;
	private String author;  
	private final String isbn;
	private double price;  
	private int quantity;
	
	public Book(String title, String author,   String isbn, double price,   int quantity) {
		this.title= title;
		this.author= author;
		this.isbn= isbn;
		this.price= price;
		this.quantity= quantity;
	}
	
	 public void  updateQuantity(int delta) {
		  quantity+= delta;
	 }
	 
	public String  getTitle() {
		return title;
	}
	 
	public String getAuthor() {
		return author;
	}

	public String getIsbn() {
		return isbn;
	}
	
	public double  getPrice() {
		return price;
		
	}
	
	public int  getQuantity() {
		return quantity;
	}
	
	//Book[Title='…', Author='…', ISBN='…', Price=$xx.xx, Qty=n] 
	    
	@Override
	public String toString() {
	    return "Book[Title='" + title +
	           "', Author='" + author +
	           "', ISBN='" + isbn +
	           "', Price=$" + String.format("%.2f", price) +
	           ", Qty=" + quantity + "]";
	}
}
