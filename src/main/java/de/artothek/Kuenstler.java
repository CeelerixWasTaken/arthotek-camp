package de.artothek;

import java.time.Year;
import java.util.Objects;

public class Kuenstler {

    private static final int FRUEHESTES_JAHR = 1000;

    private final String name;
    private final int geburtsjahr;
    private final Integer todesjahr; // null = lebt noch

    public Kuenstler(String name, int geburtsjahr) {
        this(name, geburtsjahr, null);
    }

    public Kuenstler(String name, int geburtsjahr, Integer todesjahr) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name darf nicht leer sein");
        }
        int aktuellesJahr = Year.now().getValue();
        if (geburtsjahr < FRUEHESTES_JAHR || geburtsjahr > aktuellesJahr) {
            throw new IllegalArgumentException("Unplausibles Geburtsjahr: " + geburtsjahr);
        }
        if (todesjahr != null && (todesjahr < geburtsjahr || todesjahr > aktuellesJahr)) {
            throw new IllegalArgumentException("Unplausibles Todesjahr: " + todesjahr);
        }
        this.name = name;
        this.geburtsjahr = geburtsjahr;
        this.todesjahr = todesjahr;
    }

    public boolean istLebend() {
        return todesjahr == null;
    }

    public String getName() {
        return name;
    }

    public int getGeburtsjahr() {
        return geburtsjahr;
    }

    public Integer getTodesjahr() {
        return todesjahr;
    }

    @Override
    public String toString() {
        if (istLebend()) {
            return name + " (*" + geburtsjahr + ")";
        }
        return name + " (" + geburtsjahr + "–" + todesjahr + ")";
    }

    @Override
    public boolean equals(Object kuenstler) {
        if (kuenstler instanceof Kuenstler k) {
            return Objects.equals(this.name, k.name) && this.geburtsjahr == k.geburtsjahr;
        } else {
            return false;
        }
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + (name != null ? name.hashCode() : 0);
        result = 31 * result + Integer.hashCode(this.geburtsjahr);
        return result;
    }
}
