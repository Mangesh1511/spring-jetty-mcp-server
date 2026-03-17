package com.spring.mcp.model;

import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Internal model representing a discovered MCP tool.
 * 
 * This model encapsulates all metadata about a Spring bean method
 * that has been annotated with @McpTool.
 */
public class ToolDefinition {
    
    private String toolName;
    private String description;
    private Object beanInstance;
    private Method method;
    private Map<String, Object> parameterMetadata;
    private Map<String, Object> jsonSchema;
    
    /**
     * Constructs a ToolDefinition with required fields.
     */
    public ToolDefinition(String toolName, String description, Object beanInstance, Method method) {
        this.toolName = toolName;
        this.description = description;
        this.beanInstance = beanInstance;
        this.method = method;
        this.parameterMetadata = new LinkedHashMap<>();
        this.jsonSchema = new LinkedHashMap<>();
    }
    
    // Getters and Setters
    
    public String getToolName() {
        return toolName;
    }
    
    public void setToolName(String toolName) {
        this.toolName = toolName;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Object getBeanInstance() {
        return beanInstance;
    }
    
    public void setBeanInstance(Object beanInstance) {
        this.beanInstance = beanInstance;
    }
    
    public Method getMethod() {
        return method;
    }
    
    public void setMethod(Method method) {
        this.method = method;
    }
    
    public Map<String, Object> getParameterMetadata() {
        return parameterMetadata;
    }
    
    public void setParameterMetadata(Map<String, Object> parameterMetadata) {
        this.parameterMetadata = parameterMetadata;
    }
    
    public Map<String, Object> getJsonSchema() {
        return jsonSchema;
    }
    
    public void setJsonSchema(Map<String, Object> jsonSchema) {
        this.jsonSchema = jsonSchema;
    }
    
    @Override
    public String toString() {
        return "ToolDefinition{" +
                "toolName='" + toolName + '\'' +
                ", description='" + description + '\'' +
                ", method=" + method.getName() +
                '}';
    }
}
