package com.shopson.microservices.model;

import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;

@Log4j2 
@Getter 
@Setter
public class EndpointResponse {
    
    private int statusCode;
    private String description;
    private Object requestObject;
}
