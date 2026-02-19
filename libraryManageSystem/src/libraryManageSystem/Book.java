package libraryManageSystem;

public class Book {
	private int bookid;
	private String title;
	private String author;

	
	// Constructor for book details
	public Book(int id, String title, String author) {
		this.bookid = id;
		this.title = title;
		this.author = author;
	}

	public int getId() {
		return bookid;
	}

	public String getTitle() {
		return title;
	}

	// Displaying book details
	public void displayBook() {
		System.err.println("["+"ID: " + bookid + ", Title: " + title + ", Author: " + author+"]");
	}
}
