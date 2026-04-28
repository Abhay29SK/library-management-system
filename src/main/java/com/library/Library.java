package com.library;

import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Member> members = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void addMember(Member member) {
        members.add(member);
    }

    public Book findBook(String isbn) {
        for (Book b : books) {
            if (b.getIsbn().equals(isbn)) {
                return b;
            }
        }
        return null;
    }

    public Member findMember(String id) {
        for (Member m : members) {
            if (m.getMemberId().equals(id)) {
                return m;
            }
        }
        return null;
    }

    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available!");
            return;
        }
        for (Book b : books) {
            b.display();
        }
    }

    public void displayAvailableBooks() {
        boolean found = false;
        for (Book b : books) {
            if (b.isAvailable()) {
                b.display();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No available books!");
        }
    }

    public void search(String keyword) {
        keyword = keyword.toLowerCase();
        boolean found = false;

        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(keyword) ||
                    b.getAuthor().toLowerCase().contains(keyword)) {

                b.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching books found!");
        }
    }
}