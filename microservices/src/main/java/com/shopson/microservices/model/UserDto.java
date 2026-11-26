package com.shopson.microservices.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor 
public class UserDto implements MappableDto {
    private Long userId;
    private String userName;
    private String emailAddress;
    
}
