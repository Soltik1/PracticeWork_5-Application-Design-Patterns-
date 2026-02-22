package com.pak1.module05.logger;

public class LoggerTest {

    public static void main(String[] args) {

        Logger logger = Logger.getInstance();
        logger.setLogLevel(LogLevel.INFO);
        logger.setLogFilePath("app.log");

        Runnable task1 = () -> {
            logger.log("Thread 1 info", LogLevel.INFO);
            logger.log("Thread 1 error", LogLevel.ERROR);
        };

        Runnable task2 = () -> {
            logger.log("Thread 2 warning", LogLevel.WARNING);
            logger.log("Thread 2 error", LogLevel.ERROR);
        };

        new Thread(task1).start();
        new Thread(task2).start();

        System.out.println("Logger instance hash: " + logger.hashCode());
    }
}