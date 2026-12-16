package de.artothek;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import org.springframework.stereotype.Service;

@Service
public class VermietungService {

    private static final BigDecimal SAEUMNISGEBUEHR_PRO_TAG = new BigDecimal("5.00");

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

    // Kombi-Aufgabe
    public BigDecimal zurueckgeben(Vermietung vermietung, LocalDate tatsaechlichesDatum) {
        vermietung.werk().zurueckgeben();
        long tageZuSpaet = ChronoUnit.DAYS.between(vermietung.bis(), tatsaechlichesDatum);
        if (tageZuSpaet <= 0) {
            return BigDecimal.ZERO.setScale(2);
        }
        return SAEUMNISGEBUEHR_PRO_TAG.multiply(BigDecimal.valueOf(tageZuSpaet));
    }
}
