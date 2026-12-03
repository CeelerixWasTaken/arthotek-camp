package de.artothek;

public enum Status {

    VERFUEGBAR(true),
    VERMIETET(false),
    IN_RESTAURIERUNG(false);

    private final boolean vermietbar;

    Status(boolean vermietbar) {
        this.vermietbar = vermietbar;
    }

    public boolean istVermietbar() {
        return vermietbar;
    }
}
