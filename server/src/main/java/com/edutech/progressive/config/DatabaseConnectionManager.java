package com.edutech.progressive.config;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

import javax.management.RuntimeErrorException;

public class DatabaseConnectionManager {

    private static final Properties properties = new Properties();

    static{
        loadProperties();
    }
    public static void loadProperties(){
        try(InputStream input = DriverManager.class.getClassLoader().getResourceAsStream("application.properties")){

        if(input==null){
            throw new IllegalStateException("resource.properties Not found in classpath");
        }
        properties.load(input);
    }
    catch(IOException e){
        throw new RuntimeException("Error loading properties file",e);
    }

}

public static Connection getConnection() throws SQLException{
    String url = properties.getProperty("spring.datasource.url");
    String user = properties.getProperty("spring.datasource.username.");
    String password = properties.getProperty("spring.datasource.password");
    return DriverManager.getConnection(url,user,password);
}

}