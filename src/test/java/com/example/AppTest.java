package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    public void testGreeting() {
        App app = new App();
        assertEquals("Hello Jenkins CI/CD!", app.getGreeting());
    }

    @Test
    public void testAdd() {
        App app = new App();
        assertEquals(5, app.add(2, 3));
        assertEquals(0, app.add(-2, 2));
        assertEquals(10, app.add(5, 5));
    }

    @Test
    public void testMain() {
        // Just ensure main method runs without exceptions
        assertDoesNotThrow(() -> App.main(new String[]{}));
    }
}