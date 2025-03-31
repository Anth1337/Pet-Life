package org.group70;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SettingsTest {

    private Settings settings;

    @BeforeEach
    void setUp() {
        System.out.println("setUpClass()");
        settings = new Settings();
    }

    @AfterEach
    void tearDown() {
        System.out.println("tearDownClass()");
        settings = null;
    }

    @Test
    void testConstructor() {
        assertEquals(70, settings.volume);
        assertTrue(settings.isMusicOn());
        assertTrue(settings.isSfxOn());
    }

    @Test
    void updateSettings() {
        settings.updateSettings(30, false, false);

        assertEquals(30, settings.volume);
        assertFalse(settings.isSfxOn());
        assertFalse(settings.isMusicOn());
    }

    @Test
    void isMusicOn() {
        assertTrue(settings.isMusicOn());
        settings.updateSettings(50, true, false);
        assertFalse(settings.isMusicOn());
    }

    @Test
    void isSfxOn() {
        assertTrue(settings.isSfxOn());
        settings.updateSettings(50, false, true);
        assertFalse(settings.isSfxOn());
    }
}