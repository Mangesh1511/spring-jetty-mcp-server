package com.spring.mcp.registry;

import java.lang.reflect.Method;
import java.util.*;

import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

import io.modelcontextprotocol.server.McpServerFeatures;
import io.modelcontextprotocol.server.McpSyncServer;
import io.modelcontextprotocol.spec.McpSchema.Tool;
import io.modelcontextprotocol.spec.McpSchema.CallToolRequest;
import io.modelcontextprotocol.spec.McpSchema.CallToolResult;
import io.modelcontextprotocol.spec.McpSchema.JsonSchema;

import org.springframework.beans.factory.annotation.Autowired;

@Component
public class McpServerBridge {
	private final ObjectMapper mapper = new ObjectMapper();
	@Autowired
	private McpSyncServer server;

	/**
	 * Register all tools with MCP server
	 */
	public void registerTools(Collection<ToolMetadata> tools) {

		for (ToolMetadata tool : tools) {

			Tool mcpTool = convertToMcpTool(tool);

			McpServerFeatures.SyncToolSpecification spec = McpServerFeatures.SyncToolSpecification.builder()
					.tool(mcpTool).callHandler((exchange, request) -> handleToolCall(tool, request)).build();

			server.addTool(spec);
		}
	}

	private CallToolResult handleToolCall(ToolMetadata tool, CallToolRequest request) {

		try {

			Object result = execute(tool, request.arguments());

			return CallToolResult.builder().addTextContent(result == null ? "" : result.toString()).isError(false)
					.build();

		} catch (Exception e) {

			return CallToolResult.builder().addTextContent("Tool execution failed: " + e.getMessage()).isError(true)
					.build();
		}
	}

	private Tool convertToMcpTool(ToolMetadata tool) {

		Map<String, Object> properties = new HashMap<>();
		List<String> required = new ArrayList<>();

		for (ToolParamMetadata param : tool.getParameters()) {

			Map<String, Object> paramSchema = new HashMap<>();
			paramSchema.put("type", mapType(param.getType()));
			paramSchema.put("description", param.getDescription());

			properties.put(param.getName(), paramSchema);

			if (param.isRequired()) {
				required.add(param.getName());
			}
		}

		JsonSchema inputSchema = new JsonSchema("object", properties, required, null, null, null);

		return Tool.builder().name(tool.getName()).description(tool.getDescription()).inputSchema(inputSchema).build();
	}

	/**
	 * Execute tool via reflection
	 */
	public Object execute(ToolMetadata tool, Map<String, Object> args) throws Exception {

		Method method = tool.getMethod();
		List<Object> parameters = new ArrayList<>();

		for (ToolParamMetadata param : tool.getParameters()) {

			Object rawValue = args.get(param.getName());

			Object converted = mapper.convertValue(rawValue, param.getType());

			parameters.add(converted);
		}

		return method.invoke(tool.getBean(), parameters.toArray());
	}

	private String mapType(Class<?> type) {

		if (type == int.class || type == Integer.class)
			return "integer";

		if (type == long.class || type == Long.class)
			return "integer";

		if (type == double.class || type == Double.class)
			return "number";

		if (type == boolean.class || type == Boolean.class)
			return "boolean";

		return "string";
	}
}