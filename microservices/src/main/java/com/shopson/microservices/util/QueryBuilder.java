package com.shopson.microservices.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;

import lombok.extern.log4j.Log4j2;

@Log4j2 
public class QueryBuilder {
    /**
     * Builds a query to retrieve all data from a single table
     * @param table
     * @return
     */
    public static QueryResult buildSelectAllQuery(TableMappingEnum table) {
        StringBuilder queryBuilder = new StringBuilder("SELECT ");

        List<String> sqlColumns = buildColumnList(ColumnMappingEnum.getColumnsForTable(table));
        queryBuilder.append(String.join(", ", sqlColumns));
        queryBuilder.append(" FROM ").append(table.getDbName()).append(" AS ").append(table.getFriendlyName());
        log.info("Built query: {}", queryBuilder.toString());
        return new QueryResult(queryBuilder.toString(), null);
    }

    /**
     * Builds a query to retrieve a (presumably) single row from a table with a matching ID
     * @param table
     * @param id
     * @return
     */
    public static QueryResult buildSelectByIdQuery(TableMappingEnum table, Object id) {
        StringBuilder queryBuilder = new StringBuilder("SELECT ");

        List<String> sqlColumns = buildColumnList(ColumnMappingEnum.getColumnsForTable(table));
        queryBuilder.append(String.join(", ", sqlColumns));
        queryBuilder.append(" FROM ").append(table.getDbName()).append(" AS ").append(table.getFriendlyName());
        queryBuilder.append(" WHERE ").append(table.getFriendlyName()).append(".").append(table.getPrimaryKey()).append(" = :").append(table.getPrimaryKey());
        
        Map<String, Object> parameters = new HashMap<>();
        parameters.put(table.getPrimaryKey(), id);

        log.info("Built query: {}", queryBuilder.toString());
        return new QueryResult(queryBuilder.toString(), new MapSqlParameterSource(parameters));
    }

    /**
     * Builds a sql-formatted list of columns to be used in SELECT queries
     * @param columns
     * @return
     */
    private static List<String> buildColumnList(List<ColumnMappingEnum> columns) {
        List<String> sqlColumns = new ArrayList<>();
        for (ColumnMappingEnum column : columns) {
            sqlColumns.add(column.getTable().getFriendlyName() + "." + column.getDbName() + " AS " + column.getFriendlyName());
        }
        return sqlColumns;
    }
}
