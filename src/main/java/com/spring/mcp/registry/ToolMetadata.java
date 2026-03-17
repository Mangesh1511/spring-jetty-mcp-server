package com.spring.mcp.registry;

import java.lang.reflect.Method;
import java.util.List;

public class ToolMetadata {

    private final String name;
    private final String description;
    private final Object bean;
    private final Method method;
    private final List<ToolParamMetadata> parameters;

    public ToolMetadata(String name, String description,
                        Object bean, Method method,
                        List<ToolParamMetadata> parameters) {
        this.name = name;
        this.description = description;
        this.bean = bean;
        this.method = method;
        this.parameters = parameters;
    }

    public String getName() { return name; }

    public String getDescription() { return description; }

    public Object getBean() { return bean; }

    public Method getMethod() { return method; }

    public List<ToolParamMetadata> getParameters() { return parameters; }
}