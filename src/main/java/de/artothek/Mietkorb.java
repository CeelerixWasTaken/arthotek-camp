package de.artothek;

import java.util.ArrayList;
import java.util.List;

public class Mietkorb {

    private final List<Vermietbar> positionen = new ArrayList<>();

    public void hinzufuegen(Vermietbar position) {
        if (!position.istVerfuegbar()) {
            throw new IllegalArgumentException(position.getBezeichnung() + " ist gerade nicht vermietbar");
        }
        positionen.add(position);
    }

    public int gesamtmiete() {
        int summe = 0;
        for (Vermietbar position : positionen) {
            summe += position.berechneMonatsmiete();
        }
        return summe;
    }

    public int anzahlPositionen() {
        return positionen.size();
    }
}
