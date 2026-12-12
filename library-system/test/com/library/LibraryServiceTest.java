package com.library;

import com.library.exception.LibraryException;
import com.library.model.Book;
import com.library.model.Book.Genre;
import com.library.model.Member;
import com.library.service.LibraryService;

/** Lightweight test runner (no external dependencies needed). */
public class LibraryServiceTest {
    private static int passed = 0, failed = 0;

    public static void main(String[] args) {
        test("issue marks book unavailable", () -> {
            LibraryService s = setup();
            s.issueBook(1, "B1");
            check(!s.search("Java").get(0).isAvailable());
        });
        test("cannot issue already issued book", () -> {
            LibraryService s = setup();
            s.issueBook(1, "B1");
            expectError(() -> s.issueBook(2, "B1"));
        });
        test("borrow limit enforced", () -> {
            LibraryService s = setup();
            s.issueBook(1, "B1");
            s.issueBook(1, "B2");
            expectError(() -> s.issueBook(1, "B3"));
        });
        test("return makes book available", () -> {
            LibraryService s = setup();
            s.issueBook(1, "B1");
            s.returnBook(1, "B1");
            check(s.availableBooks().size() == 3);
        });
        test("search is case-insensitive", () -> check(setup().search("jAvA").size() == 1));
        System.out.printf("%nResult: %d passed, %d failed%n", passed, failed);
        if (failed > 0) System.exit(1);
    }

    private static LibraryService setup() {
        LibraryService s = new LibraryService();
        s.addBook(new Book("B1", "Java Basics", "A", Genre.TECHNOLOGY));
        s.addBook(new Book("B2", "Physics", "B", Genre.SCIENCE));
        s.addBook(new Book("B3", "Rome", "C", Genre.HISTORY));
        s.addMember(new Member(1, "Asha"));
        s.addMember(new Member(2, "Rahul"));
        return s;
    }

    interface Body { void run() throws Exception; }

    private static void test(String name, Body b) {
        try { b.run(); passed++; System.out.println("PASS  " + name); }
        catch (Throwable t) { failed++; System.out.println("FAIL  " + name + " -> " + t); }
    }

    private static void check(boolean c) { if (!c) throw new AssertionError("check failed"); }

    private static void expectError(Body b) {
        try { b.run(); } catch (LibraryException e) { return; } catch (Exception e) { throw new AssertionError(e); }
        throw new AssertionError("expected LibraryException");
    }
}
