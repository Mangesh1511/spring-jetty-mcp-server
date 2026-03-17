package com.spring.mcp.servlet;

import io.modelcontextprotocol.server.McpSyncServer;
import io.modelcontextprotocol.server.transport.HttpServletStreamableServerTransportProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet that delegates MCP requests to the HTTP transport provider.
 * 
 * This servlet: 1. Receives POST /mcp requests 2. Delegates to
 * HttpStreamableTransportProvider 3. Returns MCP responses
 * 
 * Configuration in web.xml: <servlet> <servlet-name>mcpServlet</servlet-name>
 * <servlet-class>com.spring.mcp.servlet.McpDelegatingServlet</servlet-class>
 * </servlet> <servlet-mapping> <servlet-name>mcpServlet</servlet-name>
 * <url-pattern>/mcp</url-pattern> </servlet-mapping>
 */
public class McpDelegatingServlet extends HttpServlet {

	private static final long serialVersionUID = -395143393825928555L;

	private static final Logger logger = LoggerFactory.getLogger(McpDelegatingServlet.class);

	private HttpServletStreamableServerTransportProvider transportProvider;

	@Override
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		logger.info("Initializing MCP Delegating Servlet");

		try {
			// Get Spring application context
			WebApplicationContext context = WebApplicationContextUtils.getWebApplicationContext(getServletContext());

			if (context == null) {
				throw new ServletException("Spring WebApplicationContext not found");
			}

			// Initialize SDK transport provider from Spring context
			transportProvider = context.getBean(HttpServletStreamableServerTransportProvider.class);
			transportProvider.init(config);
			logger.info("MCP Delegating Servlet initialized successfully");

		} catch (Exception e) {
			logger.error("Error initializing MCP servlet: {}", e.getMessage(), e);
			throw new ServletException("Failed to initialize MCP servlet", e);
		}
	}

	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			transportProvider.service(request, response);
		} catch (Exception e) {
			logger.error("Error processing MCP request: {}", e.getMessage(), e);
			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			response.getWriter().write("{\"error\": \"" + e.getMessage() + "\"}");
		}
	}
}
