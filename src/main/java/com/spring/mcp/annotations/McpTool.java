package com.spring.mcp.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Annotation to mark Spring methods as MCP tools.
 * 
 * This annotation allows Spring bean methods to be discovered and exposed
 * as MCP tools that can be called by MCP clients through the HTTP transport
 * layer.
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface McpTool {

    /**
     * The name of the MCP tool.
     * This will be used to identify the tool when called from MCP clients.
     */
    String name();

    /**
     * A human-readable description of what this tool does.
     * This helps MCP clients understand the tool's purpose.
     */
    String description() default "";

    /**
     * Optional parameter metadata.
     * Can be used to provide additional information about parameters.
     */
    String params() default "";
}
