package com.shopson.microservices.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;

import com.shopson.microservices.mapper.DtoMapper;
import com.shopson.microservices.model.MappableDto;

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

        List<String> sqlColumns = buildSelectColumnList(ColumnMappingEnum.getColumnsForTable(table));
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

        List<String> sqlColumns = buildSelectColumnList(ColumnMappingEnum.getColumnsForTable(table));
        queryBuilder.append(String.join(", ", sqlColumns));
        queryBuilder.append(" FROM ").append(table.getDbName()).append(" AS ").append(table.getFriendlyName());
        queryBuilder.append(" WHERE ").append(table.getFriendlyName()).append(".").append(table.getPrimaryKey()).append(" = :").append(table.getPrimaryKey());
        
        Map<String, Object> parameters = new HashMap<>();
        parameters.put(table.getPrimaryKey(), id);

        log.info("Built query: {}", queryBuilder.toString());
        return new QueryResult(queryBuilder.toString(), new MapSqlParameterSource(parameters));
    }

    /**
     * Builds an INSERT query for a given table, inserting values from the associated DTO and mapper
     * @param <T>
     * @param table
     * @param dto
     * @param mapper
     * @return
     */
    public static <T extends MappableDto> QueryResult buildInsertQuery(TableMappingEnum table, T dto, DtoMapper<T> mapper) {
        Map<String, Object> params = new HashMap<>();
        StringBuilder queryBuilder = new StringBuilder();

        List<String> insertColumnNames = new ArrayList<>();
        List<String> insertParamNames = new ArrayList<>();

        for(ColumnMappingEnum column : buildInsertColumnList(table)) {
            insertColumnNames.add(column.getDbName());
            insertParamNames.add(":" + column.getFriendlyName());
            params.put(column.getFriendlyName(), mapper.getValue(dto, column.getDbAlias()));
        }

        queryBuilder.append("INSERT INTO ").append(table.getDbName());
        queryBuilder.append("(").append(String.join(",", insertColumnNames)).append(")");
        queryBuilder.append(" VALUES (").append(String.join(",", insertParamNames)).append(")");

        return new QueryResult(queryBuilder.toString(), new MapSqlParameterSource(params));
    }


    /**
     * Builds a sql-formatted list of columns to be used in SELECT queries
     * @param columns
     * @return
     */
    private static List<String> buildSelectColumnList(List<ColumnMappingEnum> columns) {
        List<String> sqlColumns = new ArrayList<>();
        for (ColumnMappingEnum column : columns) {
            sqlColumns.add(column.getTable().getFriendlyName() + "." + column.getDbName() + " AS " + column.getFriendlyName());
        }
        return sqlColumns;
    }

    private static List<ColumnMappingEnum> buildInsertColumnList(TableMappingEnum table) {
        List<ColumnMappingEnum> tableColumns = ColumnMappingEnum.getColumnsForTable(table)
            .stream()
            .filter(column -> !column.getDbName().equals(column.getTable().getPrimaryKey()))
            .collect(Collectors.toList());
        return tableColumns;
    }
}
