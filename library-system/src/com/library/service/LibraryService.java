package com.library.service;

import com.library.exception.LibraryException;
import com.library.model.Book;
import com.library.model.Member;

import java.util.*;
import java.util.stream.Collectors;

/** Core business logic: catalog, members, issue/return, and search. */
public class LibraryService {
    private final Map<String, Book> catalog = new LinkedHashMap<>();
    private final Map<Integer, Member> members = new HashMap<>();

    public void addBook(Book book) { catalog.put(book.getIsbn(), book); }
    public void addMember(Member m) { members.put(m.getId(), m); }

    public void issueBook(int memberId, String isbn) throws LibraryException {
        Member m = findMember(memberId);
        Book b = findBook(isbn);
        if (!b.isAvailable())
            throw new LibraryException("'" + b.getTitle() + "' is already issued.");
        if (m.getBorrowed().size() >= Member.MAX_BOOKS)
            throw new LibraryException(m.getName() + " has reached the limit of " + Member.MAX_BOOKS + " books.");
        b.setAvailable(false);
        m.getBorrowed().add(b);
    }

    public void returnBook(int memberId, String isbn) throws LibraryException {
        Member m = findMember(memberId);
        Book b = findBook(isbn);
        if (!m.getBorrowed().remove(b))
            throw new LibraryException(m.getName() + " has not borrowed '" + b.getTitle() + "'.");
        b.setAvailable(true);
    }

    /** Case-insensitive search across title and author using Streams. */
    public List<Book> search(String keyword) {
        String k = keyword.toLowerCase();
        return catalog.values().stream()
                .filter(b -> b.getTitle().toLowerCase().contains(k)
                          || b.getAuthor().toLowerCase().contains(k))
                .collect(Collectors.toList());
    }

    public Map<Book.Genre, Long> countByGenre() {
        return catalog.values().stream()
                .collect(Collectors.groupingBy(Book::getGenre, TreeMap::new, Collectors.counting()));
    }

    public List<Book> availableBooks() {
        return catalog.values().stream().filter(Book::isAvailable).collect(Collectors.toList());
    }

    public Collection<Book> allBooks() { return catalog.values(); }

    private Book findBook(String isbn) throws LibraryException {
        return Optional.ofNullable(catalog.get(isbn))
                .orElseThrow(() -> new LibraryException("No book with ISBN " + isbn));
    }

    private Member findMember(int id) throws LibraryException {
        return Optional.ofNullable(members.get(id))
                .orElseThrow(() -> new LibraryException("No member with id " + id));
    }
}
