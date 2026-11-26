package com.shopson.microservices.repository;

import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.shopson.microservices.util.QueryResult;

import lombok.extern.log4j.Log4j2;

@Repository
@Log4j2 
public class ProjectsRepository {
    protected final NamedParameterJdbcTemplate jdbcTemplate;
    
    protected ProjectsRepository(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Map<String, Object>> get(QueryResult queryResult) {
        return jdbcTemplate.queryForList(queryResult.getQuery(), queryResult.getParameters());
    }
}
