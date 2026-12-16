package de.artothek;

public abstract class Kunstwerk implements Vermietbar {

    private final String inventarnummer;
    private final String titel;
    private final Kuenstler kuenstler;
    private final int grundmiete; // in Euro pro Monat
    private Status status = Status.VERFUEGBAR;

    protected Kunstwerk(String inventarnummer, String titel, Kuenstler kuenstler, int grundmiete) {
        if (titel == null || titel.isBlank()) {
            throw new IllegalArgumentException("Titel darf nicht leer sein");
        }
        if (kuenstler == null) {
            throw new IllegalArgumentException("Kunstwerk braucht einen Künstler");
        }
        if (grundmiete < 0) {
            throw new IllegalArgumentException("Grundmiete darf nicht negativ sein");
        }
        this.inventarnummer = inventarnummer;
        this.titel = titel;
        this.kuenstler = kuenstler;
        this.grundmiete = grundmiete;
    }

    public abstract String getWerkart();

    @Override
    public String getBezeichnung() {
        return getWerkart() + " \"" + titel + "\" von " + kuenstler.getName();
    }

    @Override
    public int berechneMonatsmiete() {
        return grundmiete;
    }

    @Override
    public boolean istVerfuegbar() {
        return status.istVermietbar();
    }

    public void vermieten() {
        if (!status.istVermietbar()) {
            throw new KunstwerkNichtVerfuegbarException(titel + " ist nicht vermietbar, Status: " + status);
        }
        status = Status.VERMIETET;
    }

    public void zurueckgeben() {
        if (status != Status.VERMIETET) {
            throw new IllegalStateException(titel + " ist gar nicht vermietet");
        }
        status = Status.VERFUEGBAR;
    }

    public String getInventarnummer() {
        return inventarnummer;
    }

    public String getTitel() {
        return titel;
    }

    public Kuenstler getKuenstler() {
        return kuenstler;
    }

    public int getGrundmiete() {
        return grundmiete;
    }

    public Status getStatus() {
        return status;
    }
}
