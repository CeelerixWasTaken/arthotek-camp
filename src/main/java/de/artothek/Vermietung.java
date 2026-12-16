package de.artothek;

import java.time.LocalDate;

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
}
