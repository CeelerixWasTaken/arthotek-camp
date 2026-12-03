package de.artothek;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Wenn dieser Test grün ist, funktioniert dein Setup (JDK, Maven, IDE).
 */
class SetupTest {

    @Test
    void javaVersionIstMindestens21() {
        int version = Runtime.version().feature();
        assertTrue(version >= 21, "Du brauchst mindestens Java 21, gefunden: Java " + version);
    }
}
