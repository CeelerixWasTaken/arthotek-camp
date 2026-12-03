package de.artothek;

import java.util.List;

public class ArtothekApp {

    public static void main(String[] args) {
        Kuenstler muenter = new Kuenstler("Gabriele Münter", 1877);
        Kuenstler macke = new Kuenstler("August Macke", 1887);

        List<Kunstwerk> katalog = List.of(
                new Gemaelde("A-001", "Abend am Staffelsee", muenter, 40, 162, 114),
                new Gemaelde("A-002", "Kleines Stillleben", macke, 25, 40, 30));

        for (Kunstwerk werk : katalog) {
            System.out.println(werk.getBezeichnung() + ": " + werk.berechneMonatsmiete() + " € / Monat");
        }
    }
}
