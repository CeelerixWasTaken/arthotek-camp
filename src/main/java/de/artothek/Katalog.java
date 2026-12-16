package de.artothek;

import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

@Component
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

    // Aufgabe A
    public Set<Kuenstler> alleKuenstler() {
        Set<Kuenstler> kuenstler = new HashSet<>();
        for (Kunstwerk werk : werke.values()) {
            kuenstler.add(werk.getKuenstler());
        }
        return kuenstler;
    }

    // Aufgabe B
    public List<Gemaelde> guenstigeGemaelde(int maxMiete) {
        return werke.values().stream()
                .filter(werk -> werk.getStatus().istVermietbar())
                .filter(werk -> werk instanceof Gemaelde)
                .map(werk -> (Gemaelde) werk)
                .filter(gemaelde -> gemaelde.berechneMonatsmiete() <= maxMiete)
                .sorted(Comparator.comparingInt(Gemaelde::berechneMonatsmiete))
                .toList();
    }

    // Aufgabe B
    public Map<String, Integer> monatsumsatzProKuenstler() {
        return werke.values().stream()
                .filter(werk -> werk.getStatus() == Status.VERMIETET)
                .collect(Collectors.groupingBy(
                        werk -> werk.getKuenstler().getName(),
                        Collectors.summingInt(Kunstwerk::berechneMonatsmiete)));
    }

    // Kombi-Aufgabe
    public Optional<Kunstwerk> teuerstesVerfuegbares() {
        return werke.values().stream()
                .filter(werk -> werk.getStatus().istVermietbar())
                .max(Comparator.comparingInt(Kunstwerk::berechneMonatsmiete));
    }

    // Kombi-Aufgabe
    public List<Kunstwerk> suche(String text) {
        String gesucht = text.toLowerCase();
        return werke.values().stream()
                .filter(werk -> werk.getTitel().toLowerCase().contains(gesucht))
                .sorted(Comparator.comparing(Kunstwerk::getTitel))
                .toList();
    }
}
