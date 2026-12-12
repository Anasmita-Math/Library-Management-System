package com.library.model;

import java.util.ArrayList;
import java.util.List;

public class Member {
    public static final int MAX_BOOKS = 2;

    private final int id;
    private final String name;
    private final List<Book> borrowed = new ArrayList<>();

    public Member(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public List<Book> getBorrowed() { return borrowed; }

    @Override
    public String toString() {
        return name + " (#" + id + ", borrowed: " + borrowed.size() + ")";
    }
}
