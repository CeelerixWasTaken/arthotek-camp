package de.artothek;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Rechnet anteilige Miete aus. Pauschal: ein Monat hat 30 Tage.
 */
public final class Mietrechner {

    private static final BigDecimal TAGE_PRO_MONAT = BigDecimal.valueOf(30);
    private static final int NACHKOMMASTELLEN = 2;

    private Mietrechner() {
    }

    public static BigDecimal anteiligeMiete(int monatsmiete, long tage) {
        return BigDecimal.valueOf(monatsmiete)
                .multiply(BigDecimal.valueOf(tage))
                .divide(TAGE_PRO_MONAT, NACHKOMMASTELLEN, RoundingMode.HALF_UP);
    }
}
