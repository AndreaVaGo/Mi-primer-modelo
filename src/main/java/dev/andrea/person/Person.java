package dev.andrea.person;

import java.time.LocalDate;

public class Person {

    // 1. Attributes: the variables a Person needs
    // (firstName, lastName, documentNumber, birthYear, age)
    private String firstName;
    private String lastName;
    private String documentNumber;
    private int birthYear;
    private int age;

    // 2. Constructor: receives the data and stores it in the attributes
    public Person(String firstName, String lastName, String documentNumber, int birthYear) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.documentNumber = documentNumber;
        this.birthYear = birthYear;
        this.age = calculateAge();
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getDocumentNumber() {
        return documentNumber;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public int getAge() {
        return age;
    }

    public int calculateAge() {
        int currentYear = LocalDate.now().getYear();
        return currentYear - birthYear;
    }
}
