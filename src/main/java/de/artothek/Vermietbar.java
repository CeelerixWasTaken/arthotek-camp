package de.artothek;

/**
 * Alles, was die Artothek vermieten kann.
 */
public interface Vermietbar {

    String getBezeichnung();

    int berechneMonatsmiete();

    default boolean istVerfuegbar() {
        return true;
    }
}
