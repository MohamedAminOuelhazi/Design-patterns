package com.spaceinvaders.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.logging.FileHandler;
import java.util.logging.Formatter;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

public class GameLog {
    private static final Logger logger = Logger.getLogger("SpaceInvadersLog");
    private static final DateTimeFormatter DF = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static boolean initialized = false;

    public static synchronized void init() {
        if (initialized) return;
        try {
            Path logsDir = Path.of("logs");
            if (!Files.exists(logsDir)) Files.createDirectories(logsDir);
            FileHandler fh = new FileHandler("logs/game.log", true);
            fh.setFormatter(new Formatter() {
                @Override
                public String format(LogRecord record) {
                    String ts = LocalDateTime.now().format(DF);
                    String msg = record.getMessage();
                    String tag = "INFO";
                    String rest = msg;
                    if (msg != null && msg.startsWith("[")) {
                        int end = msg.indexOf(']');
                        if (end > 0) {
                            tag = msg.substring(1, end);
                            rest = msg.substring(end + 1).trim();
                        }
                    }
                    return String.format("[%s] [%s] %s\n", ts, tag, rest);
                }
            });
            logger.setUseParentHandlers(false);
            logger.addHandler(fh);
            logger.setLevel(Level.INFO);
            initialized = true;
        } catch (IOException e) {
            System.err.println("Failed to initialize game logger: " + e.getMessage());
        }
    }

    public static void info(String msg) {
        ensure();
        logger.log(Level.INFO, msg);
    }

    public static void stateChange(String subject, String from, String to) {
        ensure();
        logger.log(Level.INFO, String.format("[STATE] %s: %s-> %s", subject, from, to));
    }

    public static void decoratorApplied(String decorator, String target, String duration) {
        ensure();
        String dur = duration == null ? "" : (" duration=" + duration);
        logger.log(Level.INFO, String.format("[DECORATOR] %s applied to %s%s", decorator, target, dur));
    }

    public static void decoratorRemoved(String decorator, String target) {
        ensure();
        logger.log(Level.INFO, String.format("[DECORATOR] %s removed from %s", decorator, target));
    }

    public static void event(String msg) {
        ensure();
        logger.log(Level.INFO, String.format("[INFO] %s", msg));
    }

    public static void entityCreated(String type, String details) {
        ensure();
        logger.log(Level.INFO, String.format("[INFO] Created %s: %s", type, details));
    }

    public static void entityDestroyed(String type, String details) {
        ensure();
        logger.log(Level.INFO, String.format("[INFO] Destroyed %s: %s", type, details));
    }

    public static void collision(String details) {
        ensure();
        logger.log(Level.INFO, String.format("[INFO] Collision: %s", details));
    }

    private static void ensure() {
        if (!initialized) init();
    }
}
