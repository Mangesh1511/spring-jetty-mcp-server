package com.spring.mcp.registry;

public class ToolParamMetadata {

    private final String name;
    private final String description;
    private final boolean required;
    private final Class<?> type;

    public ToolParamMetadata(String name, String description,
                             boolean required, Class<?> type) {
        this.name = name;
        this.description = description;
        this.required = required;
        this.type = type;
    }

    public String getName() { return name; }

    public String getDescription() { return description; }

    public boolean isRequired() { return required; }

    public Class<?> getType() { return type; }
}