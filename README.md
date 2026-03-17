# 🚀 Spring MCP Server (Jetty + Maven)

A lightweight **Model Context Protocol (MCP) Server** built using **Spring Framework** and deployed on **Jetty**, running as part of a traditional Java web application.

This project enables dynamic tool execution via MCP using annotation-driven registration and a servlet-based request pipeline.

---

## 📌 Features

* ✅ Custom MCP server implementation
* ✅ Annotation-based tool definitions
* ✅ Servlet-based request handling (`/mcp`)
* ✅ Maven + Jetty integration
* ✅ Lightweight and deployable as WAR
* ✅ Easy to extend with new tools

---

## 🛠️ Tech Stack

* Java 17+
* Spring Framework (XML-based configuration)
* Maven
* Jetty Server
* Servlet API

---

## 📁 Project Structure

```id="t3frq4"
src/
 └── main/
     ├── java/com/spring/
     │    ├── mcp/        # MCP core logic
     │    ├── demo/       # Sample controller
     │    └── ...
     ├── resources/
     │    └── spring/     # Spring XML configs
     └── webapp/
          └── WEB-INF/
               └── web.xml
```

---

## ▶️ Running Locally

### 1. Clone the Repository

```bash id="w0k6pj"
git clone https://github.com/your-username/your-repo.git
cd your-repo
```

---

### 2. Build the Project

```bash id="6xtbq7"
mvn clean install
```

---

### 3. Run Using Jetty

```bash id="z7i9b8"
mvn jetty:run
```

---

### 4. Access Application

```id="o9m2sd"
http://localhost:8080
```

---

## 📡 MCP Endpoint

```id="7d4yqp"
POST /mcp
```

All MCP requests are handled via:

```id="8x1lmn"
McpDelegatingServlet
```

---

## 🧪 Adding a New Tool

Create a method using annotations:

```java id="r5p9xk"
@McpTool(name = "exampleTool")
public String example(
    @McpToolParam(name = "input") String input
) {
    return "Processed: " + input;
}
```

That’s it — the tool will be automatically registered at startup.

---

## 🚀 Deployment

### 📦 Build WAR File

```bash id="g8c1we"
mvn clean package
```

WAR file will be generated in:

```id="j2m9qa"
target/your-app-name.war
```

---

### 🌐 Deploy on Jetty (Standalone)

#### Option 1: Using Jetty Home

1. Copy WAR file:

```bash id="n4u8fh"
cp target/your-app-name.war <JETTY_HOME>/webapps/
```

2. Start Jetty:

```bash id="l3v0cz"
java -jar start.jar
```

---

#### Option 2: Using Embedded Jetty (Already configured)

```bash id="y7k2rp"
mvn jetty:run
```

---

### 🐳 Docker Deployment (Optional)

```bash id="x9w3ld"
# Build image
docker build -t mcp-server .

# Run container
docker run -p 8080:8080 mcp-server
```

---

## 🔗 Detailed Explanation

👉 For deep dive into architecture, tool registration, and MCP flow:

**[Read Full Blog →](https://your-blog-link.com)**

---

## 🔐 Configuration Notes

* Update Spring configs in:

  * `application-context.xml`
  * `dispatcher-servlet.xml`

* Avoid committing sensitive data

---

## 🧩 Extending the Project

* Add new tools via annotations
* Plug in caching (Redis / Memcached)
* Add authentication layer
* Enable async / streaming execution

---

## 📄 License

MIT License

---

## 👨‍💻 Author

**Mangesh Patil**
Backend Engineer | Java | Spring | System Design

---
