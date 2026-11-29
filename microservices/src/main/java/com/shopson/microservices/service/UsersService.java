package com.shopson.microservices.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.shopson.microservices.exception.RepositoryException;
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
    
    /**
     * Retrieves a list of all users from the PROJ_USERS table
     * TODO: Add pagination for when more data is loaded
     * @return A list of pojo representations of all the data rows
     */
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

    /**
     * Retrieves a specific user from the PROJ_USERS table with a matching user_id value
     * @param id - the user identifier, matching a value from PROJ_USERS.user_id
     * @return - A pojo representation of the data row
     */
    public UserDto getUserById(Long id) {
        QueryResult queryResult = QueryBuilder.buildSelectByIdQuery(TableMappingEnum.USERS, id);

        List<Map<String, Object>> rowData = projectsRepository.get(queryResult);

        UserDto user = new UserDto();
        UserMapper.getInstance().populateDto(user, rowData.getFirst());

        return user;
    }

    @Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRES_NEW, rollbackFor = Exception.class)
    public void insertUsers(List<UserDto> users) {
        try {
            List<QueryResult> insertQueries = new ArrayList<>();

            for (UserDto userDto : users) {
                insertQueries.add(QueryBuilder.buildInsertQuery(TableMappingEnum.USERS, userDto, UserMapper.getInstance()));
            }

            int rowsAffected = projectsRepository.insert(insertQueries);
            log.info("Inserted {} users", rowsAffected);
        } catch (RepositoryException e) {
            log.error("Failed to insert users", e);
        } catch (Exception e) {
            log.error("Unexpected error", e);
        }
    }

    public void updateUser(UserDto user) {

    } 

    public void deleteUser(Long userId) {

    }
}
