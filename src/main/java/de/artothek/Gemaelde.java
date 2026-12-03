package de.artothek;

public class Gemaelde extends Kunstwerk {

    private static final int GROSSFORMAT_AB_CM2 = 10_000; // 1 m²
    private static final int GROSSFORMAT_AUFSCHLAG = 15;

    private final int breiteCm;
    private final int hoeheCm;

    public Gemaelde(String inventarnummer, String titel, Kuenstler kuenstler, int grundmiete,
                    int breiteCm, int hoeheCm) {
        super(inventarnummer, titel, kuenstler, grundmiete);
        if (breiteCm <= 0 || hoeheCm <= 0) {
            throw new IllegalArgumentException("Maße müssen positiv sein");
        }
        this.breiteCm = breiteCm;
        this.hoeheCm = hoeheCm;
    }

    @Override
    public String getWerkart() {
        return "Gemälde";
    }

    @Override
    public int berechneMonatsmiete() {
        int miete = super.berechneMonatsmiete();
        if (istGrossformat()) {
            miete += GROSSFORMAT_AUFSCHLAG;
        }
        return miete;
    }

    public boolean istGrossformat() {
        return breiteCm * hoeheCm > GROSSFORMAT_AB_CM2;
    }

    public int getBreiteCm() {
        return breiteCm;
    }

    public int getHoeheCm() {
        return hoeheCm;
    }
}
