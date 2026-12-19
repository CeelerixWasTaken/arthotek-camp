package de.artothek;

import java.util.*;
import java.util.stream.Collectors;

public class Katalog {

    private final Map<String, Kunstwerk> kunstwerke = new HashMap<>();
    private final Set<Kuenstler> alleKuenstler = new HashSet<>();

    public void hinzufuegen(Kunstwerk werk) {
        if (werk == null || werk.getInventarnummer() == null) {
            throw new IllegalArgumentException("Kunstwerk braucht eine Inventarnummer");
        }
        if (kunstwerke.containsKey(werk.getInventarnummer())) {
            throw new IllegalArgumentException("Inventarnummer schon vergeben: " + werk.getInventarnummer());
        }
        kunstwerke.put(werk.getInventarnummer(), werk);
    }

    public Kunstwerk finde(String inventarnummer) {
        return kunstwerke.get(inventarnummer); // null, wenn es das Werk nicht gibt
    }

    public List<Kunstwerk> alle() {
        return List.copyOf(kunstwerke.values());
    }

    public int anzahl() {
        return kunstwerke.size();
    }

    // Aufgabe 1
    public Set<Kuenstler> getAlleKuenstler() {
//        Set<Kuenstler> alleKuenstlerFiltered = Set.copyOf(alleKuenstler);
//        alleKuenstlerFiltered.stream()
//        Set<Kunstwerk> alleKunstwerke = this.kunstwerke.values().stream().collect(Collectors.toSet());
//        System.out.println("TEST");
//        alleKunstwerke.stream().forEach(System.out::println);
//        alleKuenstlerFiltered.stream().filter(kuenstler -> alleKunstwerke.contains(kuenstler)).collect(Collectors.toSet());
//        return alleKuenstlerFiltered;
        // HOLY SHIT, die Künstler sind ja leer, ich muss ja nur das set anlegen

        // Schleifenversion
//        Set<Kuenstler> alleKuenstlerSchleife = new HashSet<>();
//        for (Kunstwerk werk : kunstwerke.values()) {
//            alleKuenstlerSchleife.add(werk.getKuenstler());
//        }
//        return alleKuenstlerSchleife;

        // Streamversion
        return kunstwerke.values().stream().map(Kunstwerk::getKuenstler).collect(Collectors.toSet());
    }

}
