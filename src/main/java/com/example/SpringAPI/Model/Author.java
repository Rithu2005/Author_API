package com.example.SpringAPI.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Author {
    @Id
    private Long Serial_Number;
    private String name;
    private String Book_Name;
    private Integer Published_Books;
    public Author(){

    }

    public Author(Long serial_Number, String name, String book_Name, Integer published_Books) {
        Serial_Number = serial_Number;
        this.name = name;
        Book_Name = book_Name;
        Published_Books = published_Books;
    }

    public Long getSerial_Number() {
        return Serial_Number;
    }

    public void setSerial_Number(Long serial_Number) {
        Serial_Number = serial_Number;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBook_Name() {
        return Book_Name;
    }

    public void setBook_Name(String book_Name) {
        Book_Name = book_Name;
    }

    public Integer getPublished_Books() {
        return Published_Books;
    }

    public void setPublished_Books(Integer published_Books) {
        Published_Books = published_Books;
    }
}
