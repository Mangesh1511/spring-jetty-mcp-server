package com.spring.mcp.registry;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.aop.support.AopUtils;
import org.springframework.beans.factory.SmartInitializingSingleton;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;
import org.springframework.aop.support.AopUtils;

import com.spring.mcp.annotations.McpTool;
import com.spring.mcp.annotations.McpToolParam;

@Component
public class ToolRegistrar implements SmartInitializingSingleton {

    @Autowired
    private ApplicationContext context;

    @Autowired
    private McpServerBridge bridge;

    private final Map<String, ToolMetadata> toolRegistry = new HashMap<>();

    @Override
    public void afterSingletonsInstantiated() {

        scanTools();

        bridge.registerTools(toolRegistry.values());

        System.out.println("Registered MCP tools: " + toolRegistry.size());
    }

    private void scanTools() {

        Map<String,McpTools> beans = context.getBeansOfType(McpTools.class);
        System.out.println("Found " + beans.size() + " McpTools beans."+beans.toString());
        for (Object bean : beans.values()) {
            for (Method method : AopUtils.getTargetClass(bean).getDeclaredMethods()) {

                if (!method.isAnnotationPresent(McpTool.class))
                    continue;

                McpTool toolAnnotation = method.getAnnotation(McpTool.class);

                List<ToolParamMetadata> params = new ArrayList<>();

                for (Parameter parameter : method.getParameters()) {

                    McpToolParam paramAnn = parameter.getAnnotation(McpToolParam.class);

                    if (paramAnn == null)
                        continue;

                    params.add(new ToolParamMetadata(
                            paramAnn.name(),
                            paramAnn.description(),
                            paramAnn.required(),
                            parameter.getType()));
                }

                ToolMetadata metadata = new ToolMetadata(
                        toolAnnotation.name(),
                        toolAnnotation.description(),
                        bean,
                        method,
                        params);

                toolRegistry.put(metadata.getName(), metadata);
            }
        }
    }
}