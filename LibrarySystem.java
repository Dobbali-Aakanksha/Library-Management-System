import java.io.*;
import java.util.*;

public class LibrarySystem {

    static Scanner sc = new Scanner(System.in);
    static final String FILE_NAME = "library.txt";

    static String username;
    static String password;

    public static void main(String[] args) {

        while (true) {

            // LOGIN
            System.out.print("Enter username to login: ");
            username = sc.nextLine();

            System.out.print("Enter password: ");
            password = sc.nextLine();

            System.out.println("\nLogin successful!\n");

            int choice;
            do {
                System.out.println("1. Add Book");
                System.out.println("2. Remove Book");
                System.out.println("3. Search Book");
                System.out.println("4. Display All Books");
                System.out.println("5. Switch to User");
                System.out.println("6. Logout");
                System.out.print("Enter your choice: ");

                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        addBook();
                        break;
                    case 2:
                        removeBook();
                        break;
                    case 3:
                        searchBook();
                        break;
                    case 4:
                        displayBooks();
                        break;
                    case 5:
                        System.out.println("Switching user...\n");
                        break;
                    case 6:
                        System.out.println("Logged out successfully.");
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice.");
                }

            } while (choice != 5);
        }
    }

    // ADD BOOK
    static void addBook() {
        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            System.out.print("Enter Book ID: ");
            String id = sc.nextLine();
            System.out.print("Enter Book Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Author Name: ");
            String author = sc.nextLine();

            fw.write(id + "," + name + "," + author + "\n");
            System.out.println("Book added successfully.\n");
        } catch (IOException e) {
            System.out.println("Error adding book.\n");
        }
    }

    // REMOVE BOOK
    static void removeBook() {
        System.out.print("Enter Book ID to remove: ");
        String removeId = sc.nextLine();

        File input = new File(FILE_NAME);
        File temp = new File("temp.txt");
        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader(input));
             BufferedWriter bw = new BufferedWriter(new FileWriter(temp))) {

            String line;
            while ((line = br.readLine()) != null) {
                String[] book = line.split(",");
                if (!book[0].equals(removeId)) {
                    bw.write(line + "\n");
                } else {
                    found = true;
                }
            }

            if (found) {
                input.delete();
                temp.renameTo(input);
                System.out.println("Book removed successfully.\n");
            } else {
                temp.delete();
                System.out.println("Book not found.\n");
            }

        } catch (IOException e) {
            System.out.println("Error removing book.\n");
        }
    }

    // SEARCH BOOK
    static void searchBook() {
        System.out.print("Enter Book ID to search: ");
        String searchId = sc.nextLine();
        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] book = line.split(",");
                if (book[0].equals(searchId)) {
                    System.out.println("Book Found:");
                    System.out.println("ID: " + book[0]);
                    System.out.println("Name: " + book[1]);
                    System.out.println("Author: " + book[2] + "\n");
                    found = true;
                    break;
                }
            }
            if (!found)
                System.out.println("Book not found.\n");
        } catch (IOException e) {
            System.out.println("Error searching book.\n");
        }
    }

    // DISPLAY BOOKS
    static void displayBooks() {
    try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
        String line;
        System.out.println("\n--- All Books ---");
        while ((line = br.readLine()) != null) {

            // skip empty or invalid lines
            if (line.trim().isEmpty())
                continue;

            String[] book = line.split(",");

            if (book.length < 3) {
                continue; // skip corrupted line
            }

            System.out.println("ID: " + book[0] +
                    " | Name: " + book[1] +
                    " | Author: " + book[2]);
        }
        System.out.println();

    } catch (IOException e) {
        System.out.println("No books available.\n");
    }
}

}
