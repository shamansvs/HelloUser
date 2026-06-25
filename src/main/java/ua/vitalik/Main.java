package ua.vitalik;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.Properties;

public class Main {
    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        LOGGER.info("Application started");
        LoadProperties loadProperties = new LoadProperties();
        Properties properties = loadProperties.loadProperties("config.properties");
        String username = properties.getProperty("username", "Default User");
        Message message = new Message("Привіт " + username + "!");
        String format = System.getProperty("output.format", "json");
        try {
            ObjectMapper objectMapper = "xml".equalsIgnoreCase(format) ? new XmlMapper() : new ObjectMapper();
            LOGGER.info(objectMapper.writeValueAsString(message));
        } catch (IOException e) {
            LOGGER.error("JSON or XML serialization error", e);
        }
        LOGGER.info("Application finished");
    }
}