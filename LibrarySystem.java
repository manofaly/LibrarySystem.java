/*This is a library inventory system. Ths system help users add books to inventory,
borrow books from inventory, return borrowed books to inventorym or display all inventory.*/

import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;

class Book {

    // declaring private variables
    private int id;
    private String title;
    private String author;
    private String isbn;
    private int numberOfPages;
    
    // default constructor
    public Book() {
        this.id = 0;
        this.title = "";
        this.author = "";
        this.isbn = "";
        this.numberOfPages = 0;
    }
    
    // parameterized constructor
    public Book(int id, String title, String author, String isbn, int numberOfPages) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.numberOfPages = numberOfPages;
    }
    
    // getter methods
    public int getId() {
            return id;
        }

        public String getTitle() {
            return title;
        }

        public String getAuthor() {
            return author;
        }

        public String getISBN() {
            return isbn;
        }

        public int getNumberOfPages() {
            return numberOfPages;
        }

        // setter methods
        public void setId(int new_id) {
            this.id = new_id;
            System.out.println("Id updated successfully.");
        }

        public void setTitle (String new_title) {
            this.title = new_title;
            System.out.println("Title updated successfully.");
        }

        public void setAuthor (String new_author) {
            this.author = new_author;
            System.out.println("Author updated successfully.");
        }

        public void setISBN(String new_isbn) {
            this.isbn = new_isbn;
            System.out.println("ISBN updated successfully.");
        }

        public void setNumberOfPages(int new_numberOfPages) {
            this.numberOfPages = new_numberOfPages;
            System.out.println("Number of Pages updated successfully.");
        }

    // Print book info method
    public void printBookInfo() {
        int bookID = getId();
        String bookTitle = getTitle();
        String bookAuthor = getAuthor();
        String bookISBN = getISBN();
        int bookPages = getNumberOfPages();

        String summary = """
          ID: %d
          Title: %s
          Author: %s
          ISBN: %s
          Number of Pages: %d""".formatted(bookID, bookTitle, bookAuthor, bookISBN, bookPages);
        
        System.out.println(summary);
        System.out.println("===========================================================");
    }

}

class Inventory {
    private ArrayList<Book> mainInventory = new ArrayList<>();    // arraylist to store inventory books
    private ArrayList<Book> borrowedInventory = new ArrayList<>();       // arraylist to track borrowed books
    
    public void addBook(Book book) {
        mainInventory.add(book);                   // add book to main inventory
        System.out.println("The book (" + book.getTitle() + ") successfully added to inventory.");
        System.out.println("===========================================================");
    }
    
    public void borrowBook(int id) {
        System.out.println("===========================================================");
        for (int i = 0; i < mainInventory.size(); i++) {
            if (mainInventory.get(i).getId() == id) {         // if ID matches
                borrowedInventory.add(mainInventory.get(i));       // add book to borrowed inventory
                mainInventory.remove(i);                           // remove book from main inventory
                System.out.println("Book successfully borrowed.");
                System.out.println("===========================================================");
                return;
            }
        }
       System.out.println("Book not found. Please try again later.");      // if ID does not match
       System.out.println("===========================================================");
    }
    
    public void returnBook(int id) {

        for (int i = 0; i < borrowedInventory.size(); i++) {
            if (borrowedInventory.get(i).getId() == id) {   // if ID matches a borrowed book
                mainInventory.add(borrowedInventory.get(i));        // add book back to main inventory
                borrowedInventory.remove(i);                        // remove book from borrowed inventory
                System.out.println("Book successfully returned to inventory.");
                System.out.println("===========================================================");
                return;
            }
        }
        System.out.println("Book not found in borrowing inventory. Please try again later");  // if ID does not match
        System.out.println("===========================================================");
    }
    
    public void printAll() {

        if (mainInventory.isEmpty()) {   // if main inventory currntly empty
            System.out.println("Inventory empty now. Please try again later.");
            return;
        }

        // if inventory not empty
        System.out.println("\nHere's a list of books currently in inventory: "); 
        for (Book book : mainInventory) {  // for every book in main inventory
            book.printBookInfo();
        }

    }
    
    public void searchByTitle(String title) {
        ArrayList<Book> matchingBooks = new ArrayList<>();   // arraylist to store results matching the search
        for (Book book : mainInventory) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {  // if a book matches search
                matchingBooks.add(book);    // add to the arraylist of matching results
            }
        }
        if (matchingBooks.isEmpty()) {        // if no matching results
            System.out.println("No matching book found. Please confirm title and try again.");

        } else {
            System.out.println("Here's a list of matching results: ");
            for (Book book : matchingBooks) {
                System.out.println("===========================");
                book.printBookInfo();
                
                
            }
        }
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        Scanner scanner = new Scanner(System.in);
        
        // adding Book objects to inventory
        inventory.addBook(new Book(001, "First Book", "omer", "1234", 180));
        inventory.addBook(new Book(002, "Second Book", "Manofaly", "5678", 300));
        inventory.addBook(new Book(003, "Third Book", "John Elliot", "9876", 500));
        
        int choice;
        
        do {
            System.out.println("\nWelcome to Our Library System.");
            System.out.println("===========================================================");
            System.out.println("Please select the number of one of the following options: ");
            System.out.print("""
                  1. Add Book
                  2. Borrow Book
                  3. Return Book
                  4. Search
                  5. Print All
                  6. Exit
                Your selection:  """);

            
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
                
                switch (choice) {
                    case 1:
                        System.out.println("\nThis page helps you add a book to inventory.");
                        System.out.println("===========================================================");
                        System.out.print("Please enter book ID: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Please enter book title: ");
                        String title = scanner.nextLine();
                        System.out.print("Please enter book author: ");
                        String author = scanner.nextLine();
                        System.out.print("Please enter book ISBN: ");
                        String isbn = scanner.nextLine();
                        System.out.print("Please enter book number_of_pages: ");
                        int pages = scanner.nextInt();
                        scanner.nextLine();
                        inventory.addBook(new Book(id, title, author, isbn, pages));
                        break;
                        
                    case 2:
                        System.out.println("\nThis page helps you borrow a book from inventory.");
                        System.out.println("===========================================================");
                        System.out.print("Please enter book ID to borrow: ");
                        inventory.borrowBook(scanner.nextInt());
                        scanner.nextLine();
                        break;
                        
                    case 3:
                        System.out.println("\nThis page helps you return a book to inventory.");
                        System.out.println("===========================================================");
                        System.out.print("Please enter book ID to return: ");
                        inventory.returnBook(scanner.nextInt());
                        scanner.nextLine();
                        break;
                        
                    case 4:
                        System.out.println("\nThis page helps you search for a book in inventory.");
                        System.out.println("===========================================================");
                        System.out.print("Please enter title of book you want to search for: ");
                        inventory.searchByTitle(scanner.nextLine());
                        break;
                        
                    case 5:
                        System.out.println("\nThis page displays all books currently inventory.");
                        System.out.println("===========================================================");
                        inventory.printAll();
                        break;
                        
                    case 6:
                        System.out.println("Exiting the system. Goodbye!");
                        System.out.println("===========================================================");
                        break;
                        
                    default:
                        System.out.println("Option invalid. Please try again");
                }
            } catch (Exception e) {
                System.out.println("Error. Please enter a valid number!");
                scanner.nextLine();
                choice = 0;          // set choice to the integer 0
            }
        } while (choice != 6);    // keep repeating until user selects option 6
        
        scanner.close();
    }
}