package com.library;

import com.library.exception.LibraryException;
import com.library.model.Book;
import com.library.model.Book.Genre;
import com.library.model.Member;
import com.library.service.LibraryService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LibraryService lib = new LibraryService();
        seed(lib);
        Scanner in = new Scanner(System.in);

        System.out.println("=== Library Management System ===");
        boolean running = true;
        while (running) {
            System.out.println("\n1) List books  2) Search  3) Issue  4) Return  5) Genre stats  0) Exit");
            System.out.print("Choice: ");
            String choice = in.hasNextLine() ? in.nextLine().trim() : "0";
            try {
                switch (choice) {
                    case "1" -> lib.allBooks().forEach(System.out::println);
                    case "2" -> {
                        System.out.print("Keyword: ");
                        var results = lib.search(in.nextLine());
                        if (results.isEmpty()) System.out.println("No matches.");
                        else results.forEach(System.out::println);
                    }
                    case "3" -> {
                        System.out.print("Member id: ");
                        int id = Integer.parseInt(in.nextLine().trim());
                        System.out.print("ISBN: ");
                        lib.issueBook(id, in.nextLine().trim());
                        System.out.println("Book issued.");
                    }
                    case "4" -> {
                        System.out.print("Member id: ");
                        int id = Integer.parseInt(in.nextLine().trim());
                        System.out.print("ISBN: ");
                        lib.returnBook(id, in.nextLine().trim());
                        System.out.println("Book returned.");
                    }
                    case "5" -> lib.countByGenre().forEach((g, c) -> System.out.println(g + ": " + c));
                    case "0" -> running = false;
                    default -> System.out.println("Invalid choice.");
                }
            } catch (LibraryException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Error: please enter a valid number.");
            }
        }
        System.out.println("Goodbye!");
    }

    private static void seed(LibraryService lib) {
        lib.addBook(new Book("B101", "Effective Java", "Joshua Bloch", Genre.TECHNOLOGY));
        lib.addBook(new Book("B102", "Clean Code", "Robert C. Martin", Genre.TECHNOLOGY));
        lib.addBook(new Book("B103", "A Brief History of Time", "Stephen Hawking", Genre.SCIENCE));
        lib.addBook(new Book("B104", "The Discovery of India", "Jawaharlal Nehru", Genre.HISTORY));
        lib.addBook(new Book("B105", "Gitanjali", "Rabindranath Tagore", Genre.FICTION));
        lib.addMember(new Member(1, "Asha"));
        lib.addMember(new Member(2, "Rahul"));
    }
}
