package libraryManageSystem;

import java.util.Scanner;

public class LibraryManagementSystem {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Wellcome to Library");
		Library library = new Library();

		int choice;

		do {
			System.out.println("--- Library Management System ---");
			System.out.println("1. Add Book");
			System.out.println("2. Display All Books");
			System.out.println("3. Search Book by BookID");
			System.out.println("4. Search Book by BookName");
			System.out.println("5. Exit");
			System.out.print("Enter your choice : ");

			choice = sc.nextInt();
			sc.nextLine(); 

			switch (choice) {
			case 1:
				System.out.print("Enter Book ID: ");
				int id = sc.nextInt();
				sc.nextLine();

				System.out.print("Enter Book Title: ");
				String title = sc.nextLine();

				System.out.print("Enter Author Name: ");
				String author = sc.nextLine();

				Book book = new Book(id, title, author);
				library.addBook(book);
				break;

			case 2:
				library.displayBooks();
				break;

			case 3:
				System.out.print("Enter Book ID to search: ");
				int searchId = sc.nextInt();
				library.searchBook(searchId);
				break;
				
			case 4:
				System.out.print("Enter Book ID to search: ");
				String searchTitle = sc.nextLine();
				library.searchBooks(searchTitle);
				break;
				
			case 5:
				System.out.println("Exiting Library System. Thank you!");
				break;

			default:
				System.out.println("Invalid choice! Try again.");
			}
		} while (choice != 5);

		sc.close();
	}
}
