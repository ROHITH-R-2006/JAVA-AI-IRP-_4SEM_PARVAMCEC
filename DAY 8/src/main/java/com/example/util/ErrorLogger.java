package com.example.util;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Map;
import java.util.stream.Collectors;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;

public final class ErrorLogger {
    private static Path logFilePath;
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    private ErrorLogger() {
        // Utility class
    }

    public static synchronized void init(ServletContext context) {
        if (logFilePath != null) {
            return;
        }
        String appRoot = context.getRealPath("/");
        if (appRoot == null) {
            appRoot = System.getProperty("user.dir");
        }
        Path logDir = Paths.get(appRoot, "WEB-INF", "logs");
        try {
            Files.createDirectories(logDir);
            logFilePath = logDir.resolve("error.log");
            if (!Files.exists(logFilePath)) {
                Files.createFile(logFilePath);
            }
        } catch (IOException e) {
            System.err.println("Unable to initialize ErrorLogger: " + e.getMessage());
            e.printStackTrace();
            logFilePath = null;
        }
    }

    public static void log(String message) {
        writeLog(message, null, null);
    }

    public static void log(String message, Throwable throwable) {
        writeLog(message, throwable, null);
    }

    public static void log(String message, HttpServletRequest request) {
        writeLog(message, null, request);
    }

    public static void log(String message, HttpServletRequest request, Throwable throwable) {
        writeLog(message, throwable, request);
    }

    private static synchronized void writeLog(String message, Throwable throwable, HttpServletRequest request) {
        if (logFilePath == null) {
            System.err.println("Error log path not initialized. Message: " + message);
            if (throwable != null) {
                throwable.printStackTrace();
            }
            return;
        }

        String timestamp = DATE_FORMAT.format(new Date());
        StringBuilder entry = new StringBuilder();
        entry.append(timestamp).append(" ERROR - ").append(message).append(System.lineSeparator());

        if (request != null) {
            entry.append("Request: ").append(formatRequest(request)).append(System.lineSeparator());
        }

        if (throwable != null) {
            entry.append("Exception: ").append(throwable.toString()).append(System.lineSeparator());
            for (StackTraceElement element : throwable.getStackTrace()) {
                entry.append("    at ").append(element.toString()).append(System.lineSeparator());
            }
        }

        entry.append("------------------------------------------------------------").append(System.lineSeparator());

        try {
            Files.writeString(logFilePath, entry.toString(), StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.err.println("Unable to write error log: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static String formatRequest(HttpServletRequest request) {
        StringBuilder builder = new StringBuilder();
        builder.append("URI=").append(request.getRequestURI());
        builder.append(", method=").append(request.getMethod());

        Map<String, String[]> parameterMap = request.getParameterMap();
        if (!parameterMap.isEmpty()) {
            builder.append(", params={");
            builder.append(parameterMap.entrySet().stream()
                    .filter(entry -> !"password".equalsIgnoreCase(entry.getKey()))
                    .map(entry -> entry.getKey() + "=" + Arrays.toString(entry.getValue()))
                    .collect(Collectors.joining(", ")));
            builder.append("}");
        }
        return builder.toString();
    }
}
