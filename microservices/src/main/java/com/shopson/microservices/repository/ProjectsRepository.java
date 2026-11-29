package com.shopson.microservices.repository;

import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.shopson.microservices.exception.RepositoryException;
import com.shopson.microservices.util.QueryResult;

import lombok.extern.log4j.Log4j2;

@Repository
@Log4j2 
public class ProjectsRepository {
    protected final NamedParameterJdbcTemplate jdbcTemplate;
    
    protected ProjectsRepository(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * Executes a SELECT query and returns the result set
     * @param queryResult - An object containing the SQL query and a map of any named parameters and their values
     * @return A list of maps, each map representing one row in the result set, mapping column names/aliases to values
     */
    public List<Map<String, Object>> get(QueryResult queryResult) {
        return jdbcTemplate.queryForList(queryResult.getQuery(), queryResult.getParameters());
    }

    /**
     * Executes one or more INSERT queries and returns the number of rows affected
     * @param queries - A list of queries and their respective parameters
     * @return An integer value representing how many rows were inserted into the database
     */
    public int insert(List<QueryResult> queries) {
        int rowsAffected = 0;
        for (QueryResult queryResult : queries) {
            rowsAffected += jdbcTemplate.update(queryResult.getQuery(), queryResult.getParameters());
        }
         if(rowsAffected == 0) {
            throw new RepositoryException("Zero rows were inserted");
        }
        return rowsAffected;
    }

    /**
     * Executes one UPDATE query and returns the numbe of rows affected
     * @param queryResult - An object containing the SQL query and a map of any named parameters and their values
     * @return
     */
    public int update(QueryResult queryResult) {
        int rowsAffected = jdbcTemplate.update(queryResult.getQuery(), queryResult.getParameters());
         if(rowsAffected == 0) {
            throw new RepositoryException("Zero rows were updated");
        }
        return rowsAffected;
    }

    /**
     * Executes one DELETE query and returns the numbe of rows affected, if any
     * @param queryResult - An object containing the SQL query and a map of any named parameters and their values
     * @param allowedToAffectNone - A boolean representing if the repository should throw an error if no rows are deleted
     * @return
     */
    public int update(QueryResult queryResult, boolean allowedToAffectNone) {
        int rowsAffected = jdbcTemplate.update(queryResult.getQuery(), queryResult.getParameters());
        if(rowsAffected == 0 && !allowedToAffectNone) {
            throw new RepositoryException("Zero rows were deleted");
        }
        return rowsAffected;
    }
}
