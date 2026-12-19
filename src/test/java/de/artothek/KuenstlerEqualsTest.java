package de.artothek;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;

/**
 * Tests für Aufgabe A (Termin 2). Kopiere diese Datei nach src/test/java/de/artothek/.
 */
class KuenstlerEqualsTest {

    @Test
    void gleicheDatenSindEqual() {
        Kuenstler a = new Kuenstler("Gabriele Münter", 1877);
        Kuenstler b = new Kuenstler("Gabriele Münter", 1877);
        assertEquals(a, b);
    }

    @Test
    void gleicheDatenHabenGleichenHashCode() {
        Kuenstler a = new Kuenstler("Gabriele Münter", 1877);
        Kuenstler b = new Kuenstler("Gabriele Münter", 1877);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    void andererNameIstNichtEqual() {
        assertNotEquals(new Kuenstler("August Macke", 1887), new Kuenstler("Franz Marc", 1887));
    }

    @Test
    void anderesGeburtsjahrIstNichtEqual() {
        assertNotEquals(new Kuenstler("Hans Müller", 1950), new Kuenstler("Hans Müller", 1980));
    }

    @Test
    void nichtEqualZuNullOderAnderemTyp() {
        Kuenstler k = new Kuenstler("August Macke", 1887);
        assertNotEquals(k, null);
        assertNotEquals(k, "August Macke");
    }

    @Test
    void setEnthaeltGleichenKuenstlerNurEinmal() {
        Set<Kuenstler> set = new HashSet<>();
        set.add(new Kuenstler("Gabriele Münter", 1877));
        set.add(new Kuenstler("Gabriele Münter", 1877));
        assertEquals(1, set.size());
        assertTrue(set.contains(new Kuenstler("Gabriele Münter", 1877)));
    }

    @Test
    void katalogListetJedenKuenstlerNurEinmal() {
        Katalog katalog = new Katalog();
        katalog.hinzufuegen(new Gemaelde("A-001", "Bild eins", new Kuenstler("Gabriele Münter", 1877), 30, 50, 40));
        katalog.hinzufuegen(new Gemaelde("A-002", "Bild zwei", new Kuenstler("Gabriele Münter", 1877), 30, 50, 40));
        katalog.hinzufuegen(new Gemaelde("A-003", "Bild drei", new Kuenstler("August Macke", 1887), 30, 50, 40));
        assertEquals(2, katalog.getAlleKuenstler().size());
    }
}
