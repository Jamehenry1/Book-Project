package org.acme.core.domain;

public class Book {

    public Long id;
    public String title;
    public String author;

    public Book() {} //this is for the framework

    // this is for the implementation so you
    public Book(String title, String author){
        this.title = title;
        this.author = author;
    }

    //Getters
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    // Setters
    public void setID(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

}