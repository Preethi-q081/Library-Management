import java.util.Scanner;

class Book {
    private String title;
    private String author;
    private boolean isAvailable;

    // Constructor
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    // Methods
    public void issueBook() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("Book issued successfully!");
        } else {
            System.out.println("Sorry, this book is already issued!");
        }
    }

    public void returnBook() {
        if (!isAvailable) {
            isAvailable = true;
            System.out.println("Book returned successfully!");
        } else {
            System.out.println("This book was not issued.");
        }
    }

    public void displayBook() {
        System.out.println("Title: " + title + " | Author: " + author + 
                           " | Status: " + (isAvailable ? "Available" : "Issued"));
    }
}

public class LibraryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Book[] books = new Book[100];
        int count = 0;

        while (true) {
            System.out.println("\n===== LIBRARY MENU =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();
                    books[count++] = new Book(title, author);
                    System.out.println("Book added successfully!");
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No books available!");
                    } else {
                        System.out.println("\n--- Book List ---");
                        for (int i = 0; i < count; i++) {
                            books[i].displayBook();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter title to search: ");
                    String searchTitle = sc.nextLine();
                    boolean found = false;
                    for (int i = 0; i < count; i++) {
                        if (books[i].getTitle().equalsIgnoreCase(searchTitle)) {
                            books[i].displayBook();
                            found = true;
                            break;
                        }
                    }
                    if (!found)
                        System.out.println("Book not found!");
                    break;

                case 4:
                    System.out.print("Enter title to issue: ");
                    String issueTitle = sc.nextLine();
                    found = false;
                    for (int i = 0; i < count; i++) {
                        if (books[i].getTitle().equalsIgnoreCase(issueTitle)) {
                            books[i].issueBook();
                            found = true;
                            break;
                        }
                    }
                    if (!found)
                        System.out.println("Book not found!");
                    break;

                case 5:
                    System.out.print("Enter title to return: ");
                    String returnTitle = sc.nextLine();
                    found = false;
                    for (int i = 0; i < count; i++) {
                        if (books[i].getTitle().equalsIgnoreCase(returnTitle)) {
                            books[i].returnBook();
                            found = true;
                            break;
                        }
                    }
                    if (!found)
                        System.out.println("Book not found!");
                    break;

                case 6:
                    System.out.println("Exiting... Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
