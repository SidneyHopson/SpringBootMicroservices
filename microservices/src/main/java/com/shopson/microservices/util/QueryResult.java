package com.shopson.microservices.util;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;

import lombok.Getter;

@Getter 
public class QueryResult {
    private final String query;
    private final MapSqlParameterSource parameters;

    public QueryResult(String query, MapSqlParameterSource parameters) {
        this.query = query;
        this.parameters = parameters;
    }
}
