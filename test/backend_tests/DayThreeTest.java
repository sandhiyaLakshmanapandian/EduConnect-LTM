package com.edutech.progressive;

import com.edutech.progressive.config.DatabaseConnectionManager;
import org.junit.jupiter.api.Test;

import java.sql.Connection;

import static org.junit.jupiter.api.Assertions.*;

public class DayThreeTest {

    @Test
    public void testGetDatabaseConnection_Day3() {

        try (Connection connection = DatabaseConnectionManager.getConnection()) {

            assertNotNull(connection, "Database connection should not be null");
            assertFalse(connection.isClosed(), "Database connection should be open");

        } catch (Exception e) {
            fail("Failed to establish database connection: " + e.getMessage());
        }
    }
}

