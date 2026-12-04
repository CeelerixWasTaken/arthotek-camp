package de.artothek;

public class ArtothekApp {

    public static void main(String[] args) {
        Kuenstler muenter = new Kuenstler("Gabriele Münter", 1877, 1962);
        Kuenstler macke = new Kuenstler("August Macke", 1887, 1914);
        Kuenstler lehmann = new Kuenstler("Lena Lehmann", 1985);

        Katalog katalog = new Katalog();
        katalog.hinzufuegen(new Gemaelde("A-001", "Abend am Staffelsee", muenter, 40, 162, 114));
        katalog.hinzufuegen(new Gemaelde("A-002", "Kleines Stillleben", macke, 25, 40, 30));
        katalog.hinzufuegen(new Skulptur("A-003", "Welle", lehmann, 60, 80));
        katalog.hinzufuegen(new Gemaelde("A-004", "Garten im Regen", macke, 35, 70, 50));

        katalog.finde("A-003").ifPresent(Kunstwerk::vermieten);

        System.out.println("Verfügbar:");
        katalog.verfuegbare().forEach(werk -> System.out.println("  " + werk.getBezeichnung()));

        System.out.println("Nach Miete sortiert:");
        for (Kunstwerk werk : katalog.sortiertNachMiete()) {
            System.out.println("  " + werk.berechneMonatsmiete() + " €  " + werk.getTitel());
        }

        System.out.println("A-999: " + katalog.finde("A-999")
                .map(Kunstwerk::getTitel)
                .orElse("nicht im Katalog"));
    }
}
