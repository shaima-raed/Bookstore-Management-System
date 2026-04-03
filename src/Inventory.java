package bookstore;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Inventory {

	private ArrayList<Book> books;
	
	public Inventory () {
		books=new ArrayList<>();
	}
	
	public void addBook(Book book) {
		books.add(book);
	}
	
	public Book findBook(String isbn) {
	for (Book b:books) {
		if (b.getIsbn() .equalsIgnoreCase(isbn)) {
		return b;			
		}
	}
	JOptionPane.showMessageDialog(null,"No book foud with ISBN:" + isbn , "Erorr", JOptionPane.ERROR_MESSAGE);
return null;
	}
	// طبعا عشان بدي ابحث عن نمط معين متكرر استخدمت كنتاينز و هي حساسة لحالة الحروف فلهيك حولت لسموول لتر
	public ArrayList<Book> searchBooks(String query) {
       ArrayList<Book> searchResults = new ArrayList<>();
        String lowerQuery = query.toLowerCase();

        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(lowerQuery) || 
                book.getAuthor().toLowerCase().contains(lowerQuery) || 
                book.getIsbn().toLowerCase().contains(lowerQuery)) {
                searchResults.add(book);
            }
        }

        if (searchResults.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No books found matching: " + query, "Info", JOptionPane.INFORMATION_MESSAGE);
        }
        
        return searchResults;
    }

    public ArrayList<Book> getAllBooks() {
        return books;
    }
	}
