package de.artothek;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;

/**
 * Tests für die Kombi-Aufgabe (Termin 3). Kopiere diese Datei nach src/test/java/de/artothek/.
 */
class VermietungKombiTest {

    private final Kuenstler macke = new Kuenstler("August Macke", 1887);

    private VermietungService neuerServiceMitEinemWerk() {
        Katalog katalog = new Katalog();
        katalog.hinzufuegen(new Gemaelde("A-001", "Garten", macke, 30, 50, 40));
        return new VermietungService(katalog);
    }

    @Test
    void verlaengernLiefertNeueVermietungMitSpaeteremEnde() {
        VermietungService service = neuerServiceMitEinemWerk();
        Vermietung original = service.vermieten("A-001", "Lena Fischer", LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 10));
        Vermietung verlaengert = original.verlaengern(LocalDate.of(2026, 1, 20));
        assertEquals(LocalDate.of(2026, 1, 20), verlaengert.bis());
        assertEquals(original.von(), verlaengert.von());
        assertEquals(original.kunde(), verlaengert.kunde());
    }

    @Test
    void verlaengernMitFruehererOderGleicherDatumIstVerboten() {
        VermietungService service = neuerServiceMitEinemWerk();
        Vermietung original = service.vermieten("A-001", "Lena Fischer", LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 10));
        assertThrows(IllegalArgumentException.class, () -> original.verlaengern(LocalDate.of(2026, 1, 10)));
    }

    @Test
    void puenktlicheRueckgabeKostetKeineSaeumnisgebuehr() {
        VermietungService service = neuerServiceMitEinemWerk();
        Vermietung vermietung = service.vermieten("A-001", "Lena Fischer", LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 10));
        BigDecimal gebuehr = service.zurueckgeben(vermietung, LocalDate.of(2026, 1, 10));
        assertEquals(new BigDecimal("0.00"), gebuehr);
    }

    @Test
    void zuSpaeteRueckgabeKostetSaeumnisgebuehrProTag() {
        VermietungService service = neuerServiceMitEinemWerk();
        Vermietung vermietung = service.vermieten("A-001", "Lena Fischer", LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 10));
        BigDecimal gebuehr = service.zurueckgeben(vermietung, LocalDate.of(2026, 1, 13));
        assertEquals(new BigDecimal("15.00"), gebuehr);
    }

    @Test
    void werkIstNachRueckgabeWiederVerfuegbar() {
        VermietungService service = neuerServiceMitEinemWerk();
        Vermietung vermietung = service.vermieten("A-001", "Lena Fischer", LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 10));
        service.zurueckgeben(vermietung, LocalDate.of(2026, 1, 10));
        assertTrue(vermietung.werk().istVerfuegbar());
    }
}
