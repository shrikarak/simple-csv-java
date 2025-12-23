package com.shrikarak.simplecsv;

public class Person {

    @CsvColumn(name = "id")
    private int id;

    @CsvColumn(name = "name")
    private String name;

    @CsvColumn(name = "email")
    private String email;

    // Getters for testing purposes
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", name='" + name + "'" +
                ", email='" + email + "'" +
                '}';
    }
}
