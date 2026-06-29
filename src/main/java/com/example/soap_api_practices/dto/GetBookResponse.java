package com.example.soap_api_practices.dto;

import jakarta.xml.bind.annotation.*;

@XmlRootElement(name = "getBookResponse", namespace = "http://example.com/book")
@XmlAccessorType(XmlAccessType.FIELD)
public class GetBookResponse {

    private String title;
    private String author;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    // getter setter
}