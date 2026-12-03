package de.artothek;

public class Skulptur extends Kunstwerk {

    private static final int SCHWER_AB_KG = 50;
    private static final int TRANSPORTAUFSCHLAG = 25;

    private final int gewichtKg;

    public Skulptur(String inventarnummer, String titel, Kuenstler kuenstler, int grundmiete,
                    int gewichtKg) {
        super(inventarnummer, titel, kuenstler, grundmiete);
        if (gewichtKg <= 0) {
            throw new IllegalArgumentException("Gewicht muss positiv sein");
        }
        this.gewichtKg = gewichtKg;
    }

    @Override
    public String getWerkart() {
        return "Skulptur";
    }

    @Override
    public int berechneMonatsmiete() {
        int miete = super.berechneMonatsmiete();
        if (gewichtKg >= SCHWER_AB_KG) {
            miete += TRANSPORTAUFSCHLAG;
        }
        return miete;
    }

    public int getGewichtKg() {
        return gewichtKg;
    }
}
