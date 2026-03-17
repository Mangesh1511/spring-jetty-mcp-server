package com.spring.mcp.tools;

import org.springframework.stereotype.Component;

import com.spring.mcp.annotations.McpTool;
import com.spring.mcp.annotations.McpToolParam;
import com.spring.mcp.registry.McpTools;

@Component
public class MathTools implements McpTools {

    @McpTool(name = "add", description = "Adds two integers together.")
    public String add(@McpToolParam(name = "a", description = "The first integer to add.", required = true) Integer a,
            @McpToolParam(name = "b", description = "The second integer to add.", required = true) Integer b) {
        if (a == 0 || b == 0 || a == null || b == null) {
            throw new IllegalArgumentException(
                    "Both parameters must be non-null and non-zero., We do some serious business here.");
        }
        int result = a + b;
        return ("result is: " + result);
    }
}