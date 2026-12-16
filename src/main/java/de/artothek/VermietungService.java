package de.artothek;

import java.time.LocalDate;

public class VermietungService {

    private final Katalog katalog;

    public VermietungService(Katalog katalog) {
        this.katalog = katalog;
    }

    public Vermietung vermieten(String inventarnummer, String kunde, LocalDate von, LocalDate bis) {
        Kunstwerk werk = katalog.finde(inventarnummer)
                .orElseThrow(() -> new IllegalArgumentException("Unbekannte Inventarnummer: " + inventarnummer));
        werk.vermieten();
        return new Vermietung(werk, kunde, von, bis);
    }
}
