package com.spring.mcp.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.modelcontextprotocol.spec.McpStreamableServerTransportProvider;
import io.modelcontextprotocol.spec.McpSchema.ServerCapabilities;
import io.modelcontextprotocol.server.McpServer;
import io.modelcontextprotocol.server.McpSyncServer;
import io.modelcontextprotocol.server.transport.HttpServletStreamableServerTransportProvider;

/**
 * Spring configuration for MCP Server integration. Defines beans for MCP server
 * bridge and HTTP transport provider.
 */
@Configuration
public class McpServerConfiguration {
	private static final Logger logger = LoggerFactory.getLogger(McpServerConfiguration.class);

	/**
	 * Create the MCP Server Bridge bean (custom bridge). This is the main handler
	 * for /mcp endpoint.
	 */
	/**
	 * Create the MCP SDK Server bean. Register Spring tools with the SDK server.
	 */
	@Bean
	public McpSyncServer mcpSyncServer(McpStreamableServerTransportProvider transportProvider) {
		logger.info("Creating MCP SDK server bean and registering Spring tools");
		return McpServer.sync(transportProvider).serverInfo("spring-mcp-server", "1.0.0")
				.capabilities(buildCapabilities()).build();
	}

	private ServerCapabilities buildCapabilities() {
		return ServerCapabilities.builder().tools(true).resources(false, true).prompts(true).logging().completions()
				.build();
	}

	@Bean
	public McpStreamableServerTransportProvider mcpTransportProvider() {
		logger.info("Creating HttpStreamableTransportProvider bean for /mcp endpoint");
		return new HttpServletStreamableServerTransportProvider.Builder().mcpEndpoint("/mcp").build();
	}
}