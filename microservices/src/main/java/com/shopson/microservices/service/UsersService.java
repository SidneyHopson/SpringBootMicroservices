package com.shopson.microservices.service;

import java.util.List;
import java.util.Map;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import com.shopson.microservices.mapper.UserMapper;
import com.shopson.microservices.model.UserDto;
import com.shopson.microservices.repository.ProjectsRepository;
import com.shopson.microservices.util.QueryBuilder;
import com.shopson.microservices.util.QueryResult;
import com.shopson.microservices.util.TableMappingEnum;

import lombok.extern.log4j.Log4j2;

@Service
@Log4j2 
public class UsersService {

    private final ProjectsRepository projectsRepository;

    public UsersService(ProjectsRepository projectsRepository) {
        this.projectsRepository = projectsRepository;
    }
    
    public List<UserDto> getAllUsers() {
        QueryResult queryResult = QueryBuilder.buildSelectAllQuery(TableMappingEnum.USERS);

        List<Map<String, Object>> rowData = projectsRepository.get(queryResult);

        List<UserDto> users = rowData.stream()
            .map(data -> {
                UserDto user = new UserDto();
                UserMapper.getInstance().populateDto(user, data);
                return user;
            })
            .toList();

        return users;
    }

    public UserDto getUserById(Long id) {
        QueryResult queryResult = QueryBuilder.buildSelectByIdQuery(TableMappingEnum.USERS, id);

        List<Map<String, Object>> rowData = projectsRepository.get(queryResult);

        UserDto user = new UserDto();
        UserMapper.getInstance().populateDto(user, rowData.getFirst());

        return user;
    }
}
