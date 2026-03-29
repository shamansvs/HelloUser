package ua.vitalik;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

public class LoadProperties {
    private static final Logger LOGGER = LoggerFactory.getLogger(LoadProperties.class);

    public Properties loadProperties(String fileName) {
        Properties externalProperties = loadExternalFile(fileName);
        return (externalProperties != null)
                ? externalProperties
                : loadInternalResource(fileName);
    }

    public Properties loadExternalFile(String fileName) {
        try (FileInputStream fis = new FileInputStream(fileName);
             InputStreamReader reader = new InputStreamReader(fis, StandardCharsets.UTF_8)) {
            Properties properties = new Properties();
            properties.load(reader);
            LOGGER.info("Properties loaded from external file: {}", fileName);
            return properties;
        } catch (IOException e) {
            LOGGER.warn("External properties file not found: {}. Trying internal resource.", fileName);
            return null;
        }
    }

    public Properties loadInternalResource(String fileName) {
        Properties properties = new Properties();
        try (InputStream is = LoadProperties.class.getClassLoader().getResourceAsStream(fileName)) {
            if (is != null) {
                try (InputStreamReader reader = new InputStreamReader(is, StandardCharsets.UTF_8)) {
                    properties.load(reader);
                    LOGGER.info("Properties loaded from internal resource: {}", fileName);
                }
            } else {
                LOGGER.error("Internal properties file not found: {}", fileName);
            }
        } catch (IOException e) {
            LOGGER.error("Failed to load internal properties file: {}", fileName, e);
        }
        return properties;
    }

}
