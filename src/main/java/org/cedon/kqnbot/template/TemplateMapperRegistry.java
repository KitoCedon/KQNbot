package org.cedon.kqnbot.template;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Component;

@Component
public class TemplateMapperRegistry {

    private final Map<Class<?>, TemplateMapper<?>> mappers = new HashMap<>();

    public void register(Class<?> clazz, TemplateMapper<?> mapper) {
        mappers.put(clazz, mapper);
    }

    public <T> TemplateMapper<T> getMapper(Class<T> vo) {
        return (TemplateMapper<T>) mappers.get(vo);
    }

}
