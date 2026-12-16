package de.artothek;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;

/**
 * Tests für Aufgabe A (Termin 3). Kopiere diese Datei nach src/test/java/de/artothek/.
 */
class VermietungTest {

    private final Kuenstler macke = new Kuenstler("August Macke", 1887);

    private Gemaelde beispielBild() {
        return new Gemaelde("A-001", "Garten", macke, 30, 50, 40); // 30 €/Monat
    }

    @Test
    void endeVorOderGleichBeginnIstVerboten() {
        Gemaelde bild = beispielBild();
        assertThrows(IllegalArgumentException.class,
                () -> new Vermietung(bild, "Lena Fischer", LocalDate.of(2026, 1, 10), LocalDate.of(2026, 1, 10)));
    }

    @Test
    void leererKundennameIstVerboten() {
        Gemaelde bild = beispielBild();
        assertThrows(IllegalArgumentException.class,
                () -> new Vermietung(bild, "  ", LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 10)));
    }

    @Test
    void vermietetesWerkKannNichtNochEinmalVermietetWerden() {
        Gemaelde bild = beispielBild();
        bild.vermieten();
        assertThrows(KunstwerkNichtVerfuegbarException.class, bild::vermieten);
    }

    @Test
    void tageZaehltDenZeitraum() {
        Vermietung v = new Vermietung(beispielBild(), "Lena Fischer", LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 31));
        assertEquals(30, v.tage());
    }

    @Test
    void gesamtmieteIstAnteiligUndKaufmaennischGerundet() {
        // 30 €/Monat, 10 von 30 Tagen: 30 * 10 / 30 = 10.00
        Vermietung v = new Vermietung(beispielBild(), "Lena Fischer", LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 11));
        assertEquals(new BigDecimal("10.00"), v.gesamtmiete());
    }

    @Test
    void gesamtmieteRundetKaufmaennisch() {
        // 20 €/Monat, 7 Tage: 20 * 7 / 30 = 4.6666... -> 4.67
        Gemaelde bild = new Gemaelde("A-002", "Hafen", macke, 20, 50, 40);
        Vermietung v = new Vermietung(bild, "Lena Fischer", LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 8));
        assertEquals(new BigDecimal("4.67"), v.gesamtmiete());
    }
}
