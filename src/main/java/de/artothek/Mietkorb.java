package de.artothek;

import java.util.ArrayList;

public class Mietkorb {
    ArrayList<Vermietbar> korbinhalt = new ArrayList<Vermietbar>();
    public Mietkorb() {}

    public void hinzufuegen(Vermietbar position) {
        if (position instanceof Kunstwerk) {
            if (((Kunstwerk) position).getStatus() != Status.VERFUEGBAR) {
                throw new IllegalArgumentException("Kunstwerk nicht verfügbar");
            }
        }
        korbinhalt.add(position);
    }

    /**
     * Sums all positions
     */
    public int gesamtmiete() {
        return korbinhalt.stream().mapToInt(Vermietbar::berechneMonatsmiete).sum();
    }

    public int anzahlPositionen() {
        return korbinhalt.size();
    }
}
