import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.time.LocalDateTime;

public class SimpleBackend {
    private static final Map<Long, Task> tasks = new ConcurrentHashMap<>();
    private static final AtomicLong idCounter = new AtomicLong();

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        
        // CORS handler
        server.createContext("/api/tasks", new TasksHandler());
        
        server.setExecutor(null);
        server.start();
        System.out.println("Backend server started on port 8080");
        System.out.println("API endpoints:");
        System.out.println("  GET    http://localhost:8080/api/tasks");
        System.out.println("  POST   http://localhost:8080/api/tasks");
        System.out.println("  DELETE http://localhost:8080/api/tasks/{id}");
    }

    static class TasksHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String method = exchange.getRequestMethod();
            String path = exchange.getRequestURI().getPath();
            
            // Set CORS headers
            exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "GET, POST, DELETE, OPTIONS");
            exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type");
            
            if (method.equals("OPTIONS")) {
                exchange.sendResponseHeaders(200, -1);
                return;
            }
            
            if (path.equals("/api/tasks")) {
                if (method.equals("GET")) {
                    handleGetTasks(exchange);
                } else if (method.equals("POST")) {
                    handleCreateTask(exchange);
                }
            } else if (path.startsWith("/api/tasks/") && method.equals("DELETE")) {
                handleDeleteTask(exchange);
            }
        }
        
        private void handleGetTasks(HttpExchange exchange) throws IOException {
            List<Task> taskList = new ArrayList<>(tasks.values());
            String json = tasksToJson(taskList);
            
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, json.getBytes().length);
            
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(json.getBytes());
            }
        }
        
        private void handleCreateTask(HttpExchange exchange) throws IOException {
            // Simple parsing - expecting JSON like {"title":"Task","description":"Desc"}
            String body = new String(exchange.getRequestBody().readAllBytes());
            String title = extractJsonValue(body, "title");
            String description = extractJsonValue(body, "description");
            
            long id = idCounter.incrementAndGet();
            Task task = new Task(id, title, description, false, LocalDateTime.now(), LocalDateTime.now());
            tasks.put(id, task);
            
            String json = taskToJson(task);
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.sendResponseHeaders(201, json.getBytes().length);
            
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(json.getBytes());
            }
        }
        
        private void handleDeleteTask(HttpExchange exchange) throws IOException {
            String path = exchange.getRequestURI().getPath();
            String idStr = path.substring("/api/tasks/".length());
            
            try {
                long id = Long.parseLong(idStr);
                if (tasks.remove(id) != null) {
                    exchange.sendResponseHeaders(204, -1);
                } else {
                    exchange.sendResponseHeaders(404, -1);
                }
            } catch (NumberFormatException e) {
                exchange.sendResponseHeaders(400, -1);
            }
        }
        
        private String extractJsonValue(String json, String key) {
            String searchKey = "\"" + key + "\":\"";
            int start = json.indexOf(searchKey);
            if (start == -1) return "";
            start += searchKey.length();
            int end = json.indexOf("\"", start);
            if (end == -1) return "";
            return json.substring(start, end);
        }
        
        private String tasksToJson(List<Task> tasks) {
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < tasks.size(); i++) {
                if (i > 0) sb.append(",");
                sb.append(taskToJson(tasks.get(i)));
            }
            sb.append("]");
            return sb.toString();
        }
        
        private String taskToJson(Task task) {
            return String.format(
                "{\"id\":%d,\"title\":\"%s\",\"description\":\"%s\",\"completed\":%b,\"createdAt\":\"%s\",\"updatedAt\":\"%s\"}",
                task.id, escapeJson(task.title), escapeJson(task.description), 
                task.completed, task.createdAt, task.updatedAt
            );
        }
        
        private String escapeJson(String str) {
            if (str == null) return "";
            return str.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n");
        }
    }
    
    static class Task {
        long id;
        String title;
        String description;
        boolean completed;
        LocalDateTime createdAt;
        LocalDateTime updatedAt;
        
        Task(long id, String title, String description, boolean completed, LocalDateTime createdAt, LocalDateTime updatedAt) {
            this.id = id;
            this.title = title;
            this.description = description;
            this.completed = completed;
            this.createdAt = createdAt;
            this.updatedAt = updatedAt;
        }
    }
}
