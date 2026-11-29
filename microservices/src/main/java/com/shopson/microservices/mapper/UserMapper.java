package com.shopson.microservices.mapper;

import com.shopson.microservices.model.UserDto;
import com.shopson.microservices.util.ColumnMappingEnum;

public class UserMapper extends DtoMapper<UserDto> {
    private static final UserMapper INSTANCE = new UserMapper();

    public static UserMapper getInstance() {
        return INSTANCE;
    }
    
    @Override
    public void initializeMappings() {
            registerSetter(ColumnMappingEnum.USER_ID.getDbAlias(), UserDto::setUserId);
            registerSetter(ColumnMappingEnum.USERNAME.getDbAlias(), UserDto::setUserName);
            registerSetter(ColumnMappingEnum.EMAIL_ADDRESS.getDbAlias(), UserDto::setEmailAddress);

            registerGetter(ColumnMappingEnum.USER_ID.getDbAlias(), UserDto::getUserId);
            registerGetter(ColumnMappingEnum.USERNAME.getDbAlias(), UserDto::getUserName);
            registerGetter(ColumnMappingEnum.EMAIL_ADDRESS.getDbAlias(), UserDto::getEmailAddress);
    }
}
