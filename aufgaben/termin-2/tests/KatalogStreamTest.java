package de.artothek;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

/**
 * Tests für Aufgabe B (Termin 2). Kopiere diese Datei nach src/test/java/de/artothek/.
 */
class KatalogStreamTest {

    private final Kuenstler muenter = new Kuenstler("Gabriele Münter", 1877);
    private final Kuenstler macke = new Kuenstler("August Macke", 1887);
    private final Kuenstler lehmann = new Kuenstler("Lena Lehmann", 1985);

    private Katalog beispielKatalog() {
        Katalog katalog = new Katalog();
        katalog.hinzufuegen(new Gemaelde("A-001", "Abend am See", muenter, 40, 162, 114)); // 55 €
        katalog.hinzufuegen(new Gemaelde("A-002", "Stillleben", macke, 25, 40, 30));       // 25 €
        katalog.hinzufuegen(new Gemaelde("A-003", "Garten", macke, 45, 70, 50));           // 45 €
        katalog.hinzufuegen(new Gemaelde("A-004", "Hafen", muenter, 30, 60, 40));          // 30 €
        katalog.hinzufuegen(new Skulptur("A-005", "Welle", lehmann, 20, 10));              // 20 €
        return katalog;
    }

    @Test
    void guenstigeGemaeldeFiltertNachTypUndMiete() {
        List<Gemaelde> ergebnis = beispielKatalog().guenstigeGemaelde(40);
        List<String> titel = ergebnis.stream().map(Kunstwerk::getTitel).toList();
        assertEquals(List.of("Stillleben", "Hafen"), titel);
    }

    @Test
    void guenstigeGemaeldeLassenVermieteteWeg() {
        Katalog katalog = beispielKatalog();
        katalog.finde("A-002").orElseThrow().vermieten();
        List<String> titel = katalog.guenstigeGemaelde(40).stream().map(Kunstwerk::getTitel).toList();
        assertEquals(List.of("Hafen"), titel);
    }

    @Test
    void grenzeIstInklusive() {
        List<String> titel = beispielKatalog().guenstigeGemaelde(45).stream().map(Kunstwerk::getTitel).toList();
        assertEquals(List.of("Stillleben", "Hafen", "Garten"), titel);
    }

    @Test
    void monatsumsatzZaehltNurVermieteteWerke() {
        Katalog katalog = beispielKatalog();
        katalog.finde("A-001").orElseThrow().vermieten();
        katalog.finde("A-004").orElseThrow().vermieten();
        katalog.finde("A-002").orElseThrow().vermieten();
        Map<String, Integer> umsatz = katalog.monatsumsatzProKuenstler();
        assertEquals(Map.of("Gabriele Münter", 85, "August Macke", 25), umsatz);
    }

    @Test
    void ohneVermietungenIstDerUmsatzLeer() {
        assertTrue(beispielKatalog().monatsumsatzProKuenstler().isEmpty());
    }
}
