package com.istad.spring.mongodb.springdatamongo.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "users")
public class User {

    @Id
    private String id;
    private String name;
    private String gender;
    private String email;

    // Default constructor needed by MongoDB
    public User() {}

    // Constructor to initialize the object with values
    public User(String name, String gender, String email) {
        this.name = name;
        this.gender = gender;
        this.email = email;
    }

    // Getters and Setters for the fields
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Optionally, override toString(), equals(), and hashCode() for better debugging and object comparison
    @Override
    public String toString() {
        return "User{id='" + id + "', name='" + name + "', gender='" + gender + "', email='" + email + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        User user = (User) o;

        return id != null ? id.equals(user.id) : user.id == null;
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}
