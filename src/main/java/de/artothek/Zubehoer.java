package de.artothek;

public class Zubehoer implements Vermietbar {

    private final String bezeichnung;
    private final int monatsmiete;

    public Zubehoer(String bezeichnung, int monatsmiete) {
        if (bezeichnung == null || bezeichnung.isBlank()) {
            throw new IllegalArgumentException("Bezeichnung darf nicht leer sein");
        }
        if (monatsmiete < 0) {
            throw new IllegalArgumentException("Miete darf nicht negativ sein");
        }
        this.bezeichnung = bezeichnung;
        this.monatsmiete = monatsmiete;
    }

    @Override
    public String getBezeichnung() {
        return bezeichnung;
    }

    @Override
    public int berechneMonatsmiete() {
        return monatsmiete;
    }
}
