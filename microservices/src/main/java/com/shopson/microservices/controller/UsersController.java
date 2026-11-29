package com.shopson.microservices.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shopson.microservices.model.EndpointResponse;
import com.shopson.microservices.model.UserDto;
import com.shopson.microservices.model.request.InsertUsersRequest;
import com.shopson.microservices.service.UsersService;

import org.springframework.web.bind.annotation.RequestBody;
import lombok.extern.log4j.Log4j2;

@RestController
@Log4j2 
@RequestMapping("/users")
public class UsersController {

    private final UsersService usersService;

    public UsersController(UsersService usersService) {
        this.usersService = usersService;
    }

     @GetMapping("/all")
    public ResponseEntity<List<UserDto>> getAllUsers() {

        return ResponseEntity.ok(usersService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id) {

        return ResponseEntity.ok(usersService.getUserById(id));
    }

    @PostMapping("/insert")
    public ResponseEntity<EndpointResponse> insertUsers(
        @RequestBody InsertUsersRequest insertUsersRequest
    ) {
        EndpointResponse response = new EndpointResponse();
        response.setRequestObject(insertUsersRequest);

        try {
            if(insertUsersRequest.getUsers() != null) {
                usersService.insertUsers(insertUsersRequest.getUsers());
                response.setStatusCode(200);
                response.setDescription("Success");
            } else {
                response.setStatusCode(400);
                response.setDescription("Invalid Request");
            }
        
        } catch (Exception e) {
            response.setStatusCode(500);
            response.setDescription(e.getMessage());
        }
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

    // @PutMapping("/update")
    // public ResponseEntity<EndpointResponse> updateUser() {

    // }

    // @DeleteMapping("/delete")
    // public ResponseEntity<EndpointResponse> deleteUser() {

    // }
    
}
