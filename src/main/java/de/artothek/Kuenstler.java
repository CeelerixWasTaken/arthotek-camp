package de.artothek;

public class Kuenstler {

    private final String name;
    private final int geburtsjahr;

    public Kuenstler(String name, int geburtsjahr) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name darf nicht leer sein");
        }
        this.name = name;
        this.geburtsjahr = geburtsjahr;
    }

    public String getName() {
        return name;
    }

    public int getGeburtsjahr() {
        return geburtsjahr;
    }

    @Override
    public String toString() {
        return name + " (*" + geburtsjahr + ")";
    }
}
