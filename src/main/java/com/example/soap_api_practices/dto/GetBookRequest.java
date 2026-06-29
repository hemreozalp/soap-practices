package com.example.soap_api_practices.dto;

import jakarta.xml.bind.annotation.*;

@XmlRootElement(name = "getBookRequest", namespace = "http://example.com/book")
@XmlAccessorType(XmlAccessType.FIELD)
public class GetBookRequest {

    @XmlElement
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
