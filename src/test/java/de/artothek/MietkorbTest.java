package de.artothek;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * Tests für die Kombi-Aufgabe. Kopiere diese Datei nach src/test/java/de/artothek/.
 */
class MietkorbTest {

    private final Kuenstler muenter = new Kuenstler("Gabriele Münter", 1877);

    @Test
    void leererKorbKostetNichts() {
        Mietkorb korb = new Mietkorb();
        assertEquals(0, korb.gesamtmiete());
        assertEquals(0, korb.anzahlPositionen());
    }

    @Test
    void zubehoerIstVermietbar() {
        Vermietbar leuchte = new Zubehoer("Bilderleuchte LED", 8);
        assertEquals("Bilderleuchte LED", leuchte.getBezeichnung());
        assertEquals(8, leuchte.berechneMonatsmiete());
    }

    @Test
    void zubehoerOhneBezeichnungIstVerboten() {
        assertThrows(IllegalArgumentException.class, () -> new Zubehoer("", 8));
    }

    @Test
    void gesamtmieteSummiertKunstwerkeUndZubehoer() {
        Mietkorb korb = new Mietkorb();
        korb.hinzufuegen(new Gemaelde("A-001", "Großes Bild", muenter, 40, 200, 100)); // 40 + 15
        korb.hinzufuegen(new Gemaelde("A-002", "Kleines Bild", muenter, 25, 40, 30));  // 25
        korb.hinzufuegen(new Zubehoer("Bilderleuchte LED", 8));                         // 8
        assertEquals(88, korb.gesamtmiete());
        assertEquals(3, korb.anzahlPositionen());
    }

    @Test
    void vermietetesKunstwerkDarfNichtInDenKorb() {
        Gemaelde bild = new Gemaelde("A-001", "Großes Bild", muenter, 40, 200, 100);
        bild.vermieten();
        Mietkorb korb = new Mietkorb();
        assertThrows(IllegalArgumentException.class, () -> korb.hinzufuegen(bild));
    }
}
