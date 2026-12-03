package de.artothek;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * Tests für Aufgabe B. Kopiere diese Datei nach src/test/java/de/artothek/.
 */
class SkulpturTest {

    private final Kuenstler kuenstlerin = new Kuenstler("Lena Lehmann", 1985);

    @Test
    void istEinKunstwerkUndVermietbar() {
        Skulptur s = new Skulptur("S-001", "Welle", kuenstlerin, 60, 10);
        assertInstanceOf(Kunstwerk.class, s);
        assertInstanceOf(Vermietbar.class, s);
    }

    @Test
    void werkartIstSkulptur() {
        Skulptur s = new Skulptur("S-001", "Welle", kuenstlerin, 60, 10);
        assertEquals("Skulptur", s.getWerkart());
        assertEquals("Skulptur \"Welle\" von Lena Lehmann", s.getBezeichnung());
    }

    @Test
    void leichteSkulpturKostetNurGrundmiete() {
        Skulptur s = new Skulptur("S-001", "Welle", kuenstlerin, 60, 49);
        assertEquals(60, s.berechneMonatsmiete());
    }

    @Test
    void ab50KiloKommtTransportaufschlagDazu() {
        Skulptur s = new Skulptur("S-002", "Fels", kuenstlerin, 60, 50);
        assertEquals(85, s.berechneMonatsmiete());
    }

    @Test
    void gewichtMussPositivSein() {
        assertThrows(IllegalArgumentException.class,
                () -> new Skulptur("S-003", "Luft", kuenstlerin, 60, 0));
    }

    @Test
    void skulpturKannVermietetWerden() {
        Skulptur s = new Skulptur("S-001", "Welle", kuenstlerin, 60, 10);
        s.vermieten();
        assertEquals(Status.VERMIETET, s.getStatus());
    }
}
