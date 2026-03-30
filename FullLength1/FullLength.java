import java.util.ArrayList; 
import java.util.List; 
import java.util.Scanner; 
class Book { 
    private String title; 
    private String author; 
    private String isbn; 
    private boolean isAvailable; 
    public Book(String title, String author, String isbn) { 
        this.title = title; 
        this.author = author; 
        this.isbn = isbn; 
        this.isAvailable = true; 
    } 
    public String getTitle() { return title; } 
    public String getAuthor() { return author; } 
    public String getIsbn() { return isbn; } 
    public boolean isAvailable() { return isAvailable; } 
    public void setAvailable(boolean available) {  
        this.isAvailable = available;  
    } 
    @Override 
    public String toString() { 
        String status = isAvailable ? "Available" : "Borrowed"; 
        return String.format("[ISBN: %-10s] %-25s by %-20s | Status: %s", isbn, title, author, 
status); 
    } 
} 
class Library { 
    private String libraryName; 
    private List<Book> books; 
    public Library(String libraryName) { 
        this.libraryName = libraryName; 
        this.books = new ArrayList<>(); 
    } 
    public void addBook(Book book) { 
        books.add(book); 
        System.out.println(">>> Added successfully: " + book.getTitle()); 
    } 
    public void displayBooks() { 
        System.out.println("\n============================================================"); 
        System.out.println(" " + libraryName.toUpperCase() + " CATALOG"); 
        System.out.println("============================================================"); 
        if (books.isEmpty()) { 
            System.out.println("No books currently in the collection."); 
        } else { 
            for (Book book : books) { 
                System.out.println(book); 
            } 
        } 
        System.out.println("============================================================\n"); 
    } 
    public Book findBook(String query) { 
        for (Book book : books) { 
            if (book.getTitle().equalsIgnoreCase(query) || book.getIsbn().equals(query)) { 
                return book; 
            } 
        } 
        return null; 
    } 
    public void borrowBook(String query) { 
        Book book = findBook(query); 
        if (book == null) { 
            System.out.println("Error: Book not found."); 
        } else if (!book.isAvailable()) { 
            System.out.println("Error: '" + book.getTitle() + "' is already checked out."); 
        } else { 
            book.setAvailable(false); 
            System.out.println("Success: You have borrowed '" + book.getTitle() + "'."); 
        } 
    } 
    public void returnBook(String query) { 
        Book book = findBook(query); 
        if (book == null) { 
            System.out.println("Error: Book not found."); 
        } else if (book.isAvailable()) { 
            System.out.println("Error: '" + book.getTitle() + "' was already in the library."); 
        } else { 
            book.setAvailable(true); 
            System.out.println("Success: Thank you for returning '" + book.getTitle() + "'."); 
        } 
    } 
} 
public class FullLength { 
    public static void main(String[] args) { 
        Scanner scanner = new Scanner(System.in); 
        System.out.print("Enter Library Name: "); 
        String libName = scanner.nextLine(); 
        Library library = new Library(libName.isEmpty() ? "Default Library" : libName); 
        boolean running = true; 
        while (running) { 
            System.out.println("\n--- Library Management System ---"); 
            System.out.println("1. Add New Book"); 
            System.out.println("2. Display Collection"); 
            System.out.println("3. Borrow a Book"); 
            System.out.println("4. Return a Book"); 
            System.out.println("5. Exit"); 
            System.out.print("Select an option (1-5): "); 
            String choice = scanner.nextLine(); 
            switch (choice) { 
                case "1": 
                    System.out.print("Enter Title: "); 
                    String title = scanner.nextLine(); 
                    System.out.print("Enter Author: "); 
                    String author = scanner.nextLine(); 
                    System.out.print("Enter ISBN: "); 
                    String isbn = scanner.nextLine(); 
                    library.addBook(new Book(title, author, isbn)); 
                    break; 
                case "2": 
                    library.displayBooks(); 
                    break; 
                case "3": 
                    System.out.print("Enter Book Title or ISBN to borrow: "); 
                    String bQuery = scanner.nextLine(); 
                    library.borrowBook(bQuery); 
                    break; 
                case "4": 
                    System.out.print("Enter Book Title or ISBN to return: "); 
                    String rQuery = scanner.nextLine(); 
                    library.returnBook(rQuery); 
                    break; 
                case "5": 
                    running = false; 
                    System.out.println("Thank you for using the Library System. Goodbye!"); 
                    break; 
                default: 
                    System.out.println("Invalid option. Please try again."); 
            } 
        } 
        scanner.close(); 
} 
} 