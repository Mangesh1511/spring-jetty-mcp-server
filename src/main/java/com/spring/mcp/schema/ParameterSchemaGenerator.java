package com.spring.mcp.schema;

import org.json.JSONArray;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.HashMap;
import java.util.Map;

/**
 * Converts Java method parameters to MCP JSON schema.
 * 
 * This component generates JSON schemas that describe method parameters,
 * making them compatible with MCP clients and enabling LLM processing.
 */
@Component
public class ParameterSchemaGenerator {
    
    private static final Logger logger = LoggerFactory.getLogger(ParameterSchemaGenerator.class);
    
    /**
     * Generate JSON schema for a method's parameters.
     * 
     * Example:
     * public String weather(String city, int days)
     * 
     * Generates:
     * {
     *   "type": "object",
     *   "properties": {
     *     "city": { "type": "string" },
     *     "days": { "type": "integer" }
     *   },
     *   "required": ["city", "days"]
     * }
     * 
     * @param method the method to generate schema for
     * @return a Map representing the JSON schema
     */
    public Map<String, Object> generateSchema(Method method) {
        Map<String, Object> schema = new HashMap<>();
        schema.put("type", "object");
        
        Parameter[] parameters = method.getParameters();
        Map<String, Object> properties = new HashMap<>();
        JSONArray required = new JSONArray();
        
        for (Parameter parameter : parameters) {
            String paramName = parameter.getName();
            Class<?> paramType = parameter.getType();
            
            properties.put(paramName, getTypeSchema(paramType));
            required.put(paramName);
        }
        
        schema.put("properties", properties);
        schema.put("required", required.toList());
        
        logger.debug("Generated schema for method {}: {}", method.getName(), schema);
        return schema;
    }
    
    /**
     * Get the JSON schema type for a Java class.
     * 
     * @param type the Java type
     * @return a Map with the JSON schema type information
     */
    private Map<String, Object> getTypeSchema(Class<?> type) {
        Map<String, Object> typeSchema = new HashMap<>();
        
        if (type == String.class) {
            typeSchema.put("type", "string");
        } else if (type == int.class || type == Integer.class) {
            typeSchema.put("type", "integer");
        } else if (type == long.class || type == Long.class) {
            typeSchema.put("type", "integer");
            typeSchema.put("format", "int64");
        } else if (type == double.class || type == Double.class) {
            typeSchema.put("type", "number");
            typeSchema.put("format", "double");
        } else if (type == float.class || type == Float.class) {
            typeSchema.put("type", "number");
            typeSchema.put("format", "float");
        } else if (type == boolean.class || type == Boolean.class) {
            typeSchema.put("type", "boolean");
        } else if (type == byte[].class) {
            typeSchema.put("type", "string");
            typeSchema.put("format", "binary");
        } else if (type.isArray()) {
            typeSchema.put("type", "array");
            typeSchema.put("items", getTypeSchema(type.getComponentType()));
        } else {
            // Default to object for complex types
            typeSchema.put("type", "object");
        }
        
        return typeSchema;
    }
}
