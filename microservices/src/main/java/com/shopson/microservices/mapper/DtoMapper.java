package com.shopson.microservices.mapper;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import com.shopson.microservices.model.MappableDto;

public class DtoMapper <T extends MappableDto>{
    private Map<String, TypedBiConsumer<T, Object>> setterMap = new HashMap<>();
    private Map<String, Function<T, ?>> getterMap = new HashMap<>();

    public DtoMapper() {
        initializeMappings();
    }

    public void initializeMappings() {}

    @SuppressWarnings("unchecked")
    public <U> void registerSetter(String fieldName, TypedBiConsumer<T, U> setter) {
        setterMap.put(fieldName, (dto, value) -> setter.accept(dto, (U)value));
    }

    public <U> void setValue(T dto, String fieldName, U value) {
        setterMap.get(fieldName).accept(dto, value);
    }

    public void populateDto(T dto, Map<String, Object> rowData) {
        for (Map.Entry<String, Object> entry : rowData.entrySet()) {
            setValue(dto, entry.getKey(), entry.getValue());
        }
    }

    public <U> void registerGetter(String fieldName, Function<T, U> getter) {
        getterMap.put(fieldName, getter);
    }

    public Object getValue(T dto, String fieldName) {
        Function<T, ?> getter = getterMap.get(fieldName);
        return getter.apply(dto);
    }
}
