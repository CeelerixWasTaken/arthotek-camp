package de.artothek;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public record Vermietung(Kunstwerk werk, String kunde, LocalDate von, LocalDate bis) {

    public Vermietung {
        if (werk == null) {
            throw new IllegalArgumentException("Kunstwerk darf nicht null sein");
        }
        if (kunde == null || kunde.isBlank()) {
            throw new IllegalArgumentException("Kunde darf nicht leer sein");
        }
        if (von == null || bis == null) {
            throw new IllegalArgumentException("Zeitraum darf nicht null sein");
        }
        if (!bis.isAfter(von)) {
            throw new IllegalArgumentException("Enddatum muss nach dem Startdatum liegen");
        }
    }

    // Aufgabe A
    public long tage() {
        return ChronoUnit.DAYS.between(von, bis);
    }

    // Aufgabe A
    public BigDecimal gesamtmiete() {
        return Mietrechner.anteiligeMiete(werk.berechneMonatsmiete(), tage());
    }

    // Kombi-Aufgabe
    public Vermietung verlaengern(LocalDate neuesBis) {
        if (neuesBis == null || !neuesBis.isAfter(bis)) {
            throw new IllegalArgumentException("Neues Enddatum muss nach dem bisherigen liegen");
        }
        return new Vermietung(werk, kunde, von, neuesBis);
    }
}
