import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.*;
import java.net.InetSocketAddress;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.nio.charset.StandardCharsets;

/**
 * MR Chatbot API Server
 * © 2025 Mohamed Riyas. All rights reserved.
 */
public class ChatbotAPI {

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/api/chat", new ChatHandler());
        server.createContext("/api/info", new InfoHandler());
        server.start();
        System.out.println("========================================");
        System.out.println("   MR Chatbot API Server Started!");
        System.out.println("   Running at: http://localhost:8080");
        System.out.println("   © 2025 Mohamed Riyas. All rights reserved.");
        System.out.println("========================================");
    }

    // ── /api/chat ──────────────────────────────────────────────
    static class ChatHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            addCORS(exchange);

            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(204, -1);
                return;
            }

            if (!"POST".equals(exchange.getRequestMethod())) {
                sendResponse(exchange, 405, "{\"error\":\"Method Not Allowed\"}");
                return;
            }

            String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            String message = extractJson(body, "message");

            if (message == null || message.isEmpty()) {
                sendResponse(exchange, 400, "{\"error\":\"Missing message field\"}");
                return;
            }

            String reply = getResponse(message.trim().toLowerCase());
            String json = "{\"reply\":\"" + escapeJson(reply) + "\",\"timestamp\":\"" +
                          LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm a")) + "\"}";
            sendResponse(exchange, 200, json);
        }
    }

    // ── /api/info ──────────────────────────────────────────────
    static class InfoHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            addCORS(exchange);

            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(204, -1);
                return;
            }

            String json = "{" +
                "\"bot\":\"MR Chatbot\"," +
                "\"version\":\"1.0\"," +
                "\"author\":\"Mohamed Riyas\"," +
                "\"date\":\"" + LocalDate.now().format(DateTimeFormatter.ofPattern("dd MMMM yyyy")) + "\"," +
                "\"time\":\"" + LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm:ss a")) + "\"," +
                "\"commands\":[\"hi\",\"date\",\"time\",\"day\",\"month\",\"year\",\"who are you\",\"who made you\",\"how are you\",\"joke\",\"help\",\"bye\"]" +
            "}";
            sendResponse(exchange, 200, json);
        }
    }

    // ── Response Logic ─────────────────────────────────────────
    static String getResponse(String input) {
        switch (input) {
            case "hi": case "hello": case "hey":
                return "Hello! How can I help you today? 😊";

            case "date": case "what is the date": case "today's date":
                return "Today's date is: " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd MMMM yyyy"));

            case "time": case "what is the time": case "current time":
                return "Current time is: " + LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm:ss a"));

            case "day": case "what day is today":
                return "Today is: " + LocalDate.now().getDayOfWeek();

            case "year":
                return "Current year is: " + LocalDate.now().getYear();

            case "month":
                return "Current month is: " + LocalDate.now().getMonth();

            case "who are you": case "what are you":
                return "I am MR Chatbot, created by Mohamed Riyas. I can answer basic questions and tell you date & time info!";

            case "who made you": case "who created you":
                return "I was created by Mohamed Riyas. 👨‍💻";

            case "what can you do": case "help":
                return "I can help you with: date, time, day, month, year, who are you, who made you, how are you, joke, bye.";

            case "joke":
                return "Why do Java developers wear glasses? Because they don't C#! 😄";

            case "how are you":
                return "I'm just a bot, but I'm running perfectly! How about you? 😄";

            case "bye": case "exit": case "quit":
                return "Goodbye! Have a great day! 👋";

            default:
                return "I'm not sure about that. Type 'help' to see what I can do.";
        }
    }

    // ── Helpers ────────────────────────────────────────────────
    static void sendResponse(HttpExchange exchange, int code, String body) throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json");
        exchange.sendResponseHeaders(code, bytes.length);
        exchange.getResponseBody().write(bytes);
        exchange.getResponseBody().close();
    }

    static void addCORS(HttpExchange exchange) {
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type");
    }

    static String extractJson(String json, String key) {
        String search = "\"" + key + "\"";
        int idx = json.indexOf(search);
        if (idx == -1) return null;
        int colon = json.indexOf(":", idx);
        int start = json.indexOf("\"", colon) + 1;
        int end = json.indexOf("\"", start);
        return json.substring(start, end);
    }

    static String escapeJson(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "");
    }
}
