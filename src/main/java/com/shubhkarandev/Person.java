package com.shubhkarandev;
/**
 * A simple, immutable record representing one customer on the waitlist.
 */
public final class Person {

    private final int id;
    private final String name;

    public Person(int id, String name) {
        if (id < 0) {
            throw new IllegalArgumentException("ID cannot be negative: " + id);
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

}