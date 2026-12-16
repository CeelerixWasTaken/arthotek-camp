package de.artothek;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Tests für Aufgabe B (Termin 3). Kopiere diese Datei nach src/test/java/de/artothek/.
 */
@SpringBootTest
class VermietungServiceSpringTest {

    @Autowired
    private VermietungService vermietungService;

    @Autowired
    private Katalog katalog;

    @Test
    void springBautVermietungServiceMitKatalog() {
        assertNotNull(vermietungService);
        assertNotNull(katalog);
    }
}
