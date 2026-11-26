package com.shopson.microservices.util;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import lombok.Getter;

@Getter 
public enum ColumnMappingEnum {

    USER_ID("user_id", "userId", TableMappingEnum.USERS),
    USERNAME("username", "userName", TableMappingEnum.USERS),
    EMAIL_ADDRESS("email", "emailAddress", TableMappingEnum.USERS),

    PROJECT_ID("project_id", "projectId", TableMappingEnum.PROJECTS),
    PROJECT_NAME("project_name", "projectName", TableMappingEnum.PROJECTS),
    DESCRIPTION("description", "description", TableMappingEnum.PROJECTS),
    PROJECT_USER_ID("user_id", "userId", TableMappingEnum.PROJECTS),

    TASK_ID("task_id", "taskId", TableMappingEnum.TASKS),
    TASK_NAME("task_name", "taskName", TableMappingEnum.TASKS),
    STATUS("status", "status", TableMappingEnum.TASKS),
    TASK_PROJECT_ID("project_id", "projectId", TableMappingEnum.TASKS);

    
    private final String dbName;
    private final String friendlyName;
    private final TableMappingEnum table;
    private final String dbAlias;

    ColumnMappingEnum(String dbName, String friendlyName, TableMappingEnum table) {
        this.dbName = dbName;
        this.friendlyName = friendlyName;
        this.table = table;
        // Postgres uses lowercase for column names unless quoted, so we can use the friendly name as the alias in lowercase
        this.dbAlias = friendlyName.toLowerCase();
    }

    public static List<ColumnMappingEnum> getColumnsForTable(TableMappingEnum table) {
        return Arrays.stream(ColumnMappingEnum.values())
                .filter(column -> column.getTable() == table)
                .collect(Collectors.toList());
    }
}
