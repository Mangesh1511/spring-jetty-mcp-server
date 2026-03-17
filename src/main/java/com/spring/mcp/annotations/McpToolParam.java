package com.spring.mcp.annotations;

import java.lang.annotation.*;

@Target(ElementType.PARAMETER)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface McpToolParam {

    /**
     * Name of the parameter exposed to MCP
     */
    String name();

    /**
     * Description for LLMs / MCP clients
     */
    String description() default "";

    /**
     * Whether the parameter is required
     */
    boolean required() default false;
}