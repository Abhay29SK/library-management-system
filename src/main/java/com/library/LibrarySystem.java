package com.library;

import java.util.Scanner;

public class LibrarySystem {

    static Scanner sc = new Scanner(System.in);
    static Library library = new Library();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n=== LIBRARY MANAGEMENT SYSTEM ===");
            System.out.println("1. Add New Book");
            System.out.println("2. Register Member");
            System.out.println("3. Display All Books");
            System.out.println("4. Display Available Books");
            System.out.println("5. Search Books");
            System.out.println("6. Borrow Book");
            System.out.println("7. Return Book");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            int choice = getInt();

            if (choice == 1) addBook();
            else if (choice == 2) addMember();
            else if (choice == 3) library.displayAllBooks();
            else if (choice == 4) library.displayAvailableBooks();
            else if (choice == 5) searchBook();
            else if (choice == 6) borrowBook();
            else if (choice == 7) returnBook();
            else if (choice == 8) return;
            else System.out.println("Invalid choice!");
        }
    }

    static void addBook() {
        System.out.println("\n=== ADD BOOK ===");

        System.out.print("ISBN: ");
        String isbn = sc.nextLine();

        System.out.print("Title: ");
        String title = sc.nextLine();

        System.out.print("Author: ");
        String author = sc.nextLine();

        System.out.print("Genre: ");
        String genre = sc.nextLine();

        library.addBook(new Book(isbn, title, author, genre));
        System.out.println("✅ Book added!");
    }

    static void addMember() {
        System.out.println("\n=== REGISTER MEMBER ===");

        System.out.print("Member ID: ");
        String id = sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Contact: ");
        String contact = sc.nextLine();

        library.addMember(new Member(id, name, contact));
        System.out.println("✅ Member added!");
    }

    static void searchBook() {
        System.out.print("Enter keyword: ");
        String key = sc.nextLine();
        library.search(key);
    }

    static void borrowBook() {
        System.out.print("Member ID: ");
        String id = sc.nextLine();

        System.out.print("Book ISBN: ");
        String isbn = sc.nextLine();

        Member m = library.findMember(id);
        Book b = library.findBook(isbn);

        if (m != null && b != null) {
            if (m.borrowBook(b)) {
                System.out.println("✅ Book borrowed!");
            } else {
                System.out.println("Book not available!");
            }
        } else {
            System.out.println("Invalid Member or Book!");
        }
    }

    static void returnBook() {
        System.out.print("Member ID: ");
        String id = sc.nextLine();

        System.out.print("Book ISBN: ");
        String isbn = sc.nextLine();

        Member m = library.findMember(id);
        Book b = library.findBook(isbn);

        if (m != null && b != null) {
            if (m.returnBook(b)) {
                System.out.println("✅ Book returned!");
            } else {
                System.out.println("This book was not borrowed!");
            }
        } else {
            System.out.println("Invalid data!");
        }
    }

    static int getInt() {
        while (true) {
            try {
                int x = sc.nextInt();
                sc.nextLine();
                return x;
            } catch (Exception e) {
                System.out.print("Enter valid number: ");
                sc.nextLine();
            }
        }
    }
}