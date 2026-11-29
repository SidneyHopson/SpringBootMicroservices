package com.shopson.microservices.model.request;

import java.util.List;

import com.shopson.microservices.model.UserDto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InsertUsersRequest {
    List<UserDto> users;
}
