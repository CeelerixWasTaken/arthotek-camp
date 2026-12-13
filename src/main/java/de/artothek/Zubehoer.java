package de.artothek;

public class Zubehoer implements Vermietbar {
    private String bezeichnung;
    private int monatsmiete;
    private Status status = Status.VERFUEGBAR;

    public Zubehoer(String bezeichnung, int monatsmiete) {

        if(bezeichnung.isBlank()) throw new IllegalArgumentException("Bezeichnung shell not be blanc");
        if(monatsmiete < 0) throw new IllegalArgumentException("Monatsmiete shell not be negative");

        this.bezeichnung = bezeichnung;
        this.monatsmiete = monatsmiete;
    }

    @Override
    public String getBezeichnung() {
        return this.bezeichnung;
    }

    @Override
    public int berechneMonatsmiete() {
        return this.monatsmiete;
    }
}
