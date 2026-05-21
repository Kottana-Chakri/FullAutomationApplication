package com.vit.FullArchitecture.Utils;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;

    public static void loadConfig() {

        properties = new Properties();

        try(
            InputStream inputStream =
            ConfigReader.class
            .getClassLoader()
            .getResourceAsStream(
                    "config.properties")
        )
        {

            if(inputStream==null){

                throw new RuntimeException(
                        "config.properties not found");
            }

            properties.load(inputStream);

        }
        catch(Exception e){

            throw new RuntimeException("Failed to load config",e);
        }
    }

    public static String getProperty(String key){

        if(properties==null){

            loadConfig();

        }

        String value =properties.getProperty(key);

        if(value==null){

            throw new RuntimeException("Property Not Found: "+ key);

        }

        return value;
    }
}