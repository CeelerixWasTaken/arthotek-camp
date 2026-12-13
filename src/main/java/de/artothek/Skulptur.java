package de.artothek;

public class Skulptur extends Kunstwerk {
    private static final int GEWICHTSZUSCHLAG = 25;
    private static final int GEWICHTSGRENZE = 50;
    private final int gewichtKg;

    public Skulptur(String inventarnummer, String titel, Kuenstler kuenstler, int grundmiete, int gewichtKg) {
        super(inventarnummer,titel,kuenstler,grundmiete);
        if (gewichtKg <= 0) {
            throw new IllegalArgumentException("Gewicht muss größer 0 sein");
        }
        this.gewichtKg = gewichtKg;
    }

    @Override
    public String getWerkart() {
        return "Skulptur";
    }

    @Override
    public int berechneMonatsmiete() {
        int miete = this.getGrundmiete();
        if (this.getGewichtKg() >= GEWICHTSGRENZE) {
            miete += GEWICHTSZUSCHLAG;
        }

        return miete;
    }

    /// GETTER ///
    public int getGewichtKg() {
        return this.gewichtKg;
    }
}
