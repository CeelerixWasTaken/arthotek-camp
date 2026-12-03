package de.artothek;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Tests für Aufgabe A. Kopiere diese Datei nach src/test/java/de/artothek/.
 */
class KuenstlerTest {

    @Test
    void lebenderKuenstlerHatKeinTodesjahr() {
        Kuenstler k = new Kuenstler("Lena Lehmann", 1985);
        assertTrue(k.istLebend());
        assertNull(k.getTodesjahr());
    }

    @Test
    void verstorbenerKuenstlerMitTodesjahr() {
        Kuenstler k = new Kuenstler("August Macke", 1887, 1914);
        assertFalse(k.istLebend());
        assertEquals(1914, (int) k.getTodesjahr());
    }

    @Test
    void leererNameIstVerboten() {
        assertThrows(IllegalArgumentException.class, () -> new Kuenstler("  ", 1985));
    }

    @Test
    void geburtsjahrInDerZukunftIstVerboten() {
        assertThrows(IllegalArgumentException.class, () -> new Kuenstler("Zeitreisende", 3000));
    }

    @Test
    void geburtsjahrVorDemJahr1000IstVerboten() {
        assertThrows(IllegalArgumentException.class, () -> new Kuenstler("Tippfehler", 187));
    }

    @Test
    void todesjahrVorDemGeburtsjahrIstVerboten() {
        assertThrows(IllegalArgumentException.class, () -> new Kuenstler("Rückwärts", 1900, 1850));
    }

    @Test
    void todesjahrInDerZukunftIstVerboten() {
        assertThrows(IllegalArgumentException.class, () -> new Kuenstler("Hellseherin", 1980, 3000));
    }

    @Test
    void geburtsUndTodesjahrDuerfenGleichSein() {
        Kuenstler k = new Kuenstler("Kurzes Leben", 1900, 1900);
        assertFalse(k.istLebend());
    }
}
