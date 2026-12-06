package com.api.utilities;

import java.io.*;
import java.util.Objects;
import java.util.Properties;

public final class ConfigManager {

    private ConfigManager() {
    }

    private static Properties prop = new Properties();
    private static String configPath = "config/config.properties";
    private static String env = "";

    static {

        env = System.getProperty("env", "test").toLowerCase().trim();
            switch (env) {
                case "dev" -> configPath = "config/config.dev.properties";
                case "test" -> configPath = "config/config.test.properties";
                case "uat" -> configPath = "config/config.uat.properties";
                default -> configPath = "config/config.test.properties";
            }


        InputStream inputStream = Thread.currentThread().getContextClassLoader().getResourceAsStream(configPath);

        if (Objects.isNull(inputStream))
            throw new RuntimeException("Config file not found at the given path. Please check the path: " + configPath);

        try {

            prop.load(inputStream);

        } catch (
                FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (
                IOException e) {
            throw new RuntimeException(e);
        }

    }

    public static String getProperty(String key) {

        return prop.getProperty(key);

    }

}
