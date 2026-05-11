📚 Library Management System

A simple Java Console-Based Library Management System built using Object-Oriented Programming (OOP) concepts. This project allows users to manage books in a library by adding, displaying, and searching books by ID or title.

🚀 Features
➕ Add a new book
📖 Display all available books
🔍 Search for a book by:
Book ID
Book Title
📚 Preloaded with 15 popular books
❌ Exit the application
🛠️ Technologies Used
☕ Java
📦 ArrayList
🧠 Object-Oriented Programming (Classes, Objects, Constructors)
🎯 Scanner for user input
📂 Project Structure

LibraryManagementSystem/
│── src/
│   └── libraryManageSystem/
│       ├── Book.java
│       ├── Library.java
│       └── LibraryManagementSystem.java
│── README.md


📘 Class Description
Book.java

Represents a book with the following attributes:

bookid – Unique ID of the book
title – Name of the book
author – Author of the book
Methods:
getId()
getTitle()
displayBook()
Library.java

Manages the collection of books using ArrayList<Book>.

Methods:
addBook(Book book)
displayBooks()
searchBook(int id)
searchBooks(String title)

The constructor initializes the library with 15 predefined books.

LibraryManagementSystem.java

Contains the main() method and menu-driven logic for interacting with the user.

📚 Preloaded Books

Some books included by default:

The Alchemist
Atomic Habits
Rich Dad Poor Dad
Deep Work
Sapiens
The Psychology of Money
▶️ How to Run the Project
1️⃣ Clone the Repository
git clone https://github.com/your-username/LibraryManagementSystem.git
2️⃣ Open in Your IDE

Open the project in any Java IDE such as:

Eclipse IDE
IntelliJ IDEA
VS Code
3️⃣ Run the Main Class

Execute:

libraryManageSystem.LibraryManagementSystem
🖥️ Sample Output
Wellcome to Library

--- Library Management System ---
1. Add Book
2. Display All Books
3. Search Book by BookID
4. Search Book by BookName
5. Exit
Enter your choice:
🎯 Concepts Demonstrated
Classes and Objects
Constructors
Encapsulation
ArrayList Collection
Menu-Driven Programs
User Input Handling
Method Overloading
🔮 Future Enhancements
🗑️ Delete a book
✏️ Update book details
💾 Save books to a file or database
👤 Borrow and return books
📅 Due date management
