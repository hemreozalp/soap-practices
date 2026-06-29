package com.example.soap_api_practices.mapper;

import com.example.soap_api_practices.dto.GetBookResponse;
import com.example.soap_api_practices.model.Book;

public class BookMapper {

    public GetBookResponse toResponse(Book book) {
        GetBookResponse response = new GetBookResponse();
        response.setTitle(book.getTitle());
        response.setAuthor(book.getAuthor());
        return response;
    }
}