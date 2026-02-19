package libraryManageSystem;

import java.util.ArrayList;

public class Library {
	
	public ArrayList<Book> books = new ArrayList<>();

	public Library() {
		books.add(new Book(1, "The Alchemist", "Paulo Coelho"));
		books.add(new Book(2, "Atomic Habits", "James Clear"));
		books.add(new Book(3, "Rich Dad Poor Dad", "Robert Kiyosaki"));
		books.add(new Book(4, "Think and Grow Rich", "Napoleon Hill"));
		books.add(new Book(5, "The Power of Habit", "Charles Duhigg"));
		books.add(new Book(6, "Deep Work", "Cal Newport"));
		books.add(new Book(7, "Ikigai", "Hector Garcia"));
		books.add(new Book(8, "The 7 Habits of Highly Effective People", "Stephen Covey"));
		books.add(new Book(9, "Zero to One", "Peter Thiel"));
		books.add(new Book(10, "The Psychology of Money", "Morgan Housel"));
		books.add(new Book(11, "Start With Why", "Simon Sinek"));
		books.add(new Book(12, "Can't Hurt Me", "David Goggins"));
		books.add(new Book(13, "The Subtle Art of Not Giving ", "Mark Manson"));
		books.add(new Book(14, "Sapiens", "Yuval Noah Harari"));
		books.add(new Book(15, "The Lean Startup", "Eric Ries"));
	}
	
	// Adding new book records
	public void addBook(Book book) {
		books.add(book);
		System.out.println("Book added successfully!");
	}

	// Displaying all books
	public void displayBooks() {
		if (books.isEmpty()) {
			System.out.println("No books available.");
			return;
		}

		for (Book book : books) {
			book.displayBook();
		}
	}

	// Searching books by bookID
	public void searchBook(int id) {
		for (Book book : books) {
			if (book.getId() == id) {
				System.out.println("Book found:");
				book.displayBook();
				return;
			}
		}
		System.out.println("Book not found!");
	}
	
	// Searching books by bookName
	public void searchBooks(String title) {
		for (Book book : books) {
			if (book.getTitle().equalsIgnoreCase(title)) {
				System.out.println("Book found:");
				book.displayBook();
				return;
			}
		}
		System.out.println("Book not found!");
	}

	}
