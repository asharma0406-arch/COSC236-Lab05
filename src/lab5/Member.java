package lab5;

import java.util.ArrayList;
import java.util.Iterator;

public class Member {

	private String name;
	// changed PaperBook to Book
	private ArrayList<Book> borrowedBooks; // Book class dependency
	
	public Member(String name) {
		this.name = name;
		this.borrowedBooks = new ArrayList<>();
	}
	public String getName() {
		return name;
	}
	
	// changed PaperBook to Book
	public ArrayList<Book> getBorrowedBooks() { 
		return borrowedBooks;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String toString() {
		return "Member: " + name;
	}
	
	// changed PaperBook to Book
	public void borrowBook(Book book) {
		if (book != null && book.getIsAvailable() == true) {
			borrowedBooks.add(book);
			book.setIsAvailable(false);
		}
	}
	
	// changed PaperBook to Book
	public void returnBook(Book book) {
		if (book != null) {
			borrowedBooks.remove(book);
			book.setIsAvailable(true);
		}
	}
	public void listBorrowedBooks() {
		// changed PaperBook to Book
		for (Book book : borrowedBooks)
			System.out.println(book); // book.toString()
	}
	public int borrowedBooksCount() {
		return borrowedBooks.size();
	}
	public void returnAllBooks() {
		// changed PaperBook to Book
		Iterator<Book> bookIterator = borrowedBooks.iterator();
	    while(bookIterator.hasNext()) {
		   	 Book book = bookIterator.next(); // changed PaperBook to Book
		   	 book.setIsAvailable(true);
	    }
	    borrowedBooks.clear(); // clear array of borrowed books
	}
}
