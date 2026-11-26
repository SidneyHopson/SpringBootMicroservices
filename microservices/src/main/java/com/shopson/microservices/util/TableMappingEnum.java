package com.shopson.microservices.util;

import lombok.Getter;

@Getter 
public enum TableMappingEnum {
    
    USERS("PROJ_USERS", "Users", "user_id"),
    PROJECTS("PROJ_PROJECTS", "Projects", "project_id"),
    TASKS("PROJ_TASKS", "Tasks", "task_id");

    private final String dbName;
    private final String friendlyName;
    private final String primaryKey;

    TableMappingEnum(String dbName, String friendlyName, String primaryKey) {
        this.dbName = dbName;
        this.friendlyName = friendlyName;
        this.primaryKey = primaryKey;
    }
}
