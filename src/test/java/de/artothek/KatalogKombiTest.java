package de.artothek;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

/**
 * Tests für die Kombi-Aufgabe (Termin 2). Kopiere diese Datei nach src/test/java/de/artothek/.
 */
class KatalogKombiTest {

    private final Kuenstler macke = new Kuenstler("August Macke", 1887);

    @Test
    void zubehoerIstImmerVerfuegbar() {
        Vermietbar leuchte = new Zubehoer("Bilderleuchte LED", 8);
        assertTrue(leuchte.istVerfuegbar());
    }

    @Test
    void kunstwerkIstNurVerfuegbarWennVermietbar() {
        Gemaelde bild = new Gemaelde("A-001", "Garten", macke, 30, 50, 40);
        assertTrue(bild.istVerfuegbar());
        bild.vermieten();
        assertFalse(bild.istVerfuegbar());
    }

    @Test
    void teuerstesVerfuegbaresWerk() {
        Katalog katalog = new Katalog();
        katalog.hinzufuegen(new Gemaelde("A-001", "Klein", macke, 20, 40, 30));
        katalog.hinzufuegen(new Gemaelde("A-002", "Mittel", macke, 35, 40, 30));
        katalog.hinzufuegen(new Gemaelde("A-003", "Teuer", macke, 90, 40, 30));
        katalog.finde("A-003").orElseThrow().vermieten();
        assertEquals("Mittel", katalog.teuerstesVerfuegbares().orElseThrow().getTitel());
    }

    @Test
    void ohneVerfuegbareWerkeIstDasErgebnisLeer() {
        Katalog katalog = new Katalog();
        assertTrue(katalog.teuerstesVerfuegbares().isEmpty());
    }

    @Test
    void sucheIgnoriertGrossKleinschreibungUndSortiertNachTitel() {
        Katalog katalog = new Katalog();
        katalog.hinzufuegen(new Gemaelde("A-001", "Sommergarten", macke, 30, 40, 30));
        katalog.hinzufuegen(new Gemaelde("A-002", "Hafen", macke, 30, 40, 30));
        katalog.hinzufuegen(new Gemaelde("A-003", "Garten im Regen", macke, 30, 40, 30));
        List<String> titel = katalog.suche("GARTEN").stream().map(Kunstwerk::getTitel).toList();
        assertEquals(List.of("Garten im Regen", "Sommergarten"), titel);
    }
}
