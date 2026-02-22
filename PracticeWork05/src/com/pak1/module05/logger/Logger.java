package com.pak1.module05.logger;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {

    private static volatile Logger instance;

    private LogLevel currentLevel = LogLevel.INFO;
    private String logFilePath = "app.log";

    private final Object lock = new Object();

    private Logger() {
    }

    public static Logger getInstance() {
        if (instance == null) {
            synchronized (Logger.class) {
                if (instance == null) {
                    instance = new Logger();
                }
            }
        }
        return instance;
    }

    public void setLogLevel(LogLevel level) {
        this.currentLevel = level;
    }

    public void setLogFilePath(String path) {
        this.logFilePath = path;
    }

    public void log(String message, LogLevel level) {
        if (level.ordinal() < currentLevel.ordinal()) {
            return;
        }

        synchronized (lock) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(logFilePath, true))) {

                String time = LocalDateTime.now()
                        .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

                writer.write(time + " [" + level + "] " + message);
                writer.newLine();

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public void loadConfig(String configFile) {
        try (BufferedReader reader = new BufferedReader(new FileReader(configFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("level=")) {
                    currentLevel = LogLevel.valueOf(line.split("=")[1]);
                }
                if (line.startsWith("path=")) {
                    logFilePath = line.split("=")[1];
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}