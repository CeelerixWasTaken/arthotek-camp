package de.artothek;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Katalog {

    private final Map<String, Kunstwerk> werke = new HashMap<>();

    public void hinzufuegen(Kunstwerk werk) {
        if (werk == null || werk.getInventarnummer() == null) {
            throw new IllegalArgumentException("Kunstwerk braucht eine Inventarnummer");
        }
        if (werke.containsKey(werk.getInventarnummer())) {
            throw new IllegalArgumentException("Inventarnummer schon vergeben: " + werk.getInventarnummer());
        }
        werke.put(werk.getInventarnummer(), werk);
    }

    public Kunstwerk finde(String inventarnummer) {
        return werke.get(inventarnummer); // null, wenn es das Werk nicht gibt
    }

    public List<Kunstwerk> alle() {
        return List.copyOf(werke.values());
    }

    public int anzahl() {
        return werke.size();
    }
}
