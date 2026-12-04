package de.artothek;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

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

    public Optional<Kunstwerk> finde(String inventarnummer) {
        return Optional.ofNullable(werke.get(inventarnummer));
    }

    public List<Kunstwerk> alle() {
        return List.copyOf(werke.values());
    }

    public int anzahl() {
        return werke.size();
    }

    public List<Kunstwerk> verfuegbare() {
        return werke.values().stream()
                .filter(werk -> werk.getStatus().istVermietbar())
                .toList();
    }

    public List<Kunstwerk> sortiertNachMiete() {
        return werke.values().stream()
                .sorted(Comparator.comparingInt(Kunstwerk::berechneMonatsmiete))
                .toList();
    }
}
