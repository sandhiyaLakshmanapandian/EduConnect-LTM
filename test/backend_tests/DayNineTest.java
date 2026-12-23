package com.edutech.progressive;

import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import static org.junit.jupiter.api.Assertions.*;

public class DayNineTest {

    @Test
    void testSpringBootApplicationAnnotation_Day9() {

        SpringBootApplication annotation = EduConnectApplication.class
                .getAnnotation(SpringBootApplication.class);

        assertNotNull(
                annotation,
                "EduConnectApplication must use @SpringBootApplication");
    }
}