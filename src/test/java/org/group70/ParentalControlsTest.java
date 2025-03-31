package org.group70;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;
class ParentalControlsTest {

    private ParentalControls controls;

    @BeforeEach
    void setUp() {
        File file = new File("parentalControls.json");
        if (file.exists()) file.delete();
        controls = new ParentalControls();  // now it falls back to default
    }

    @AfterEach
    void tearDown() {
        System.out.println("tearDownClass()");
        controls = null;
    }

    @Test
    void testConstructor() {
        assertNotNull(controls);
        assertNotNull(controls.statistics);
        assertNotNull(controls.allowedPlayTime);
        assertNotNull(controls.lastSaved);
        assertEquals("hardcodedPassword", controls.parentPassword);
    }

    @Test
    void checkPassword() {
        assertTrue(controls.checkPassword("hardcodedPassword"));
    }

    @Test
    void changePassword() {
        controls.changePassword("newPass123");
        assertTrue(controls.checkPassword("newPass123"));
    }

    @Test
    void resetPlaytime() {
        controls.statistics.totalMinutes = 90;
        controls.statistics.sessionCount = 3;
        controls.statistics.averageMinutes = 30;

        controls.resetPlaytime();

        assertEquals(0, controls.statistics.totalMinutes);
        assertEquals(0, controls.statistics.sessionCount);
        assertEquals(0, controls.statistics.averageMinutes);
    }

    @Test
    void updateSession() {
        controls.resetPlaytime();

        controls.updateSession(20); // 1st session
        assertEquals(20, controls.statistics.totalMinutes);
        assertEquals(1, controls.statistics.sessionCount);
        assertEquals(20, controls.statistics.averageMinutes);

        controls.updateSession(40); // 2nd session
        assertEquals(60, controls.statistics.totalMinutes);
        assertEquals(2, controls.statistics.sessionCount);
        assertEquals(30, controls.statistics.averageMinutes);
    }
}