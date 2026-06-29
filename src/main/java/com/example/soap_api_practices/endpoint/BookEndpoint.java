package com.example.soap_api_practices.endpoint;

import com.example.soap_api_practices.dto.GetBookRequest;
import com.example.soap_api_practices.dto.GetBookResponse;
import com.example.soap_api_practices.service.BookService;
import jakarta.annotation.PostConstruct;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import com.example.soap_api_practices.model.Book;

@Endpoint
public class BookEndpoint {

    private static final String NAMESPACE = "http://example.com/book";

    private final BookService bookService;

    public BookEndpoint(BookService bookService) {
        this.bookService = bookService;
    }

    @PostConstruct
    public void init() {
        System.out.println("BOOK ENDPOINT LOADED");
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "getBookRequest")
    @ResponsePayload
    public GetBookResponse getBook(@RequestPayload GetBookRequest request) {

        Book book = bookService.getBookById(request.getId());

        GetBookResponse response = new GetBookResponse();
        response.setTitle(book.getTitle());
        response.setAuthor(book.getAuthor());
        System.out.println("ID = " + request.getId());
        System.out.println(request);
        return response;
    }
}
