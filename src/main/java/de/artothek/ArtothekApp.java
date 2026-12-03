package de.artothek;

import java.util.List;

public class ArtothekApp {

    public static void main(String[] args) {
        Kuenstler muenter = new Kuenstler("Gabriele Münter", 1877, 1962);
        Kuenstler macke = new Kuenstler("August Macke", 1887, 1914);
        Kuenstler lehmann = new Kuenstler("Lena Lehmann", 1985);

        List<Kunstwerk> katalog = List.of(
                new Gemaelde("A-001", "Abend am Staffelsee", muenter, 40, 162, 114),
                new Gemaelde("A-002", "Kleines Stillleben", macke, 25, 40, 30),
                new Skulptur("A-003", "Welle", lehmann, 60, 80));

        for (Kunstwerk werk : katalog) {
            System.out.println(werk.getBezeichnung() + ": " + werk.berechneMonatsmiete() + " € / Monat");
        }

        Mietkorb korb = new Mietkorb();
        korb.hinzufuegen(katalog.get(0));
        korb.hinzufuegen(new Zubehoer("Bilderleuchte LED", 8));
        System.out.println("Mietkorb: " + korb.anzahlPositionen() + " Positionen, "
                + korb.gesamtmiete() + " € / Monat");
    }
}
