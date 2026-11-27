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
		BorrowingServiceAPI borrowingService = new BorrowingService();

		BorrowingBookResult borrowingResult =
				borrowingService.borrowBook(this, book);

		System.out.println("Success: " + borrowingResult.isSuccess()
				+ ": " + borrowingResult.getMessage());
	}
	
	// changed PaperBook to Book
	public void returnBook(Book book) {
		BorrowingServiceAPI borrowingService = new BorrowingService();

		BorrowingBookResult borrowingResult =
				borrowingService.returnBook(this, book);

		System.out.println("Success: " + borrowingResult.isSuccess()
				+ ": " + borrowingResult.getMessage());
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
		ArrayList<Book> books = new ArrayList<>(borrowedBooks);

		for (Book book : books) {
			returnBook(book);
		}
	}
}
