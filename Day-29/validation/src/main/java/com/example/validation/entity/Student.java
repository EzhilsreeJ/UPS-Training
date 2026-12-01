package com.example.validation.entity;

import jakarta.validation.constraints.*;

public class Student {

    @NotBlank(message = "Name is required")
    private String name;

    @Min(value = 16, message = "Age must be at least 16")
    private int age;

    @Max(value = 100, message = "Mark must be at most 100")
    private int mark;

    @Email
    private String email;

    public Student() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getMark() {
        return mark;
    }

    public void setMark(int mark) {
        this.mark = mark;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}