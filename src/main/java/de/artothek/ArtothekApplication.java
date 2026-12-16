package de.artothek;

import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ArtothekApplication implements CommandLineRunner {

    private final Katalog katalog;
    private final VermietungService vermietungService;

    public ArtothekApplication(Katalog katalog, VermietungService vermietungService) {
        this.katalog = katalog;
        this.vermietungService = vermietungService;
    }

    public static void main(String[] args) {
        SpringApplication.run(ArtothekApplication.class, args);
    }

    @Override
    public void run(String... args) {
        Kuenstler muenter = new Kuenstler("Gabriele Münter", 1877, 1962);
        Kuenstler macke = new Kuenstler("August Macke", 1887, 1914);
        Kuenstler lehmann = new Kuenstler("Lena Lehmann", 1985);

        katalog.hinzufuegen(new Gemaelde("A-001", "Abend am Staffelsee", muenter, 40, 162, 114));
        katalog.hinzufuegen(new Gemaelde("A-002", "Kleines Stillleben", macke, 25, 40, 30));
        katalog.hinzufuegen(new Skulptur("A-003", "Welle", lehmann, 60, 80));
        katalog.hinzufuegen(new Gemaelde("A-004", "Garten im Regen", macke, 35, 70, 50));

        Vermietung vermietung = vermietungService.vermieten("A-003", "Lena Fischer",
                LocalDate.of(2026, 3, 1), LocalDate.of(2026, 3, 15));
        System.out.println("Vermietet: " + vermietung.werk().getBezeichnung()
                + " für " + vermietung.gesamtmiete() + " €");

        System.out.println("Verfügbar:");
        katalog.verfuegbare().forEach(werk -> System.out.println("  " + werk.getBezeichnung()));
    }
}
