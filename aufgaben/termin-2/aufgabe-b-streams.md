# Aufgabe B – Suchen und Auswerten mit Streams

**Zeit:** ca. 15 Minuten · **Voraussetzung:** Stand `termin-2-live-b`

Zwei Fragen hört die Artothek ständig:
„Habt ihr ein Gemälde für höchstens 40 € im Monat?“ und „Wie viel Miete bringt welcher Künstler gerade ein?“
Beides beantwortest du mit einem Stream in `Katalog`.

## Was du tun sollst

1. **`List<Gemaelde> guenstigeGemaelde(int maxMiete)`**
   - nur Gemälde, keine Skulpturen
   - nur verfügbare Werke
   - Monatsmiete höchstens `maxMiete` (die Grenze zählt mit)
   - aufsteigend nach Monatsmiete sortiert
2. **`Map<String, Integer> monatsumsatzProKuenstler()`**
   - nur Werke, die gerade vermietet sind
   - Schlüssel: Name des Künstlers, Wert: Summe der Monatsmieten seiner vermieteten Werke

## Tests

Kopiere `tests/KatalogStreamTest.java` nach `src/test/java/de/artothek/` und mach alle Tests grün.

## Hinweise

<details>
<summary>Hinweis 1 – Denkanstoß</summary>

Schreib die Anforderung als Kette auf, bevor du codest: Woher kommen die Daten? Welche Filter?
Was wird umgewandelt? Wie wird sortiert? Was kommt am Ende heraus? Jeder Schritt ist eine Zeile im Stream.

</details>

<details>
<summary>Hinweis 2 – Konkreter Tipp</summary>

- Aus einem `Kunstwerk` wird ein `Gemaelde` mit zwei Schritten:
  `.filter(werk -> werk instanceof Gemaelde)` und `.map(werk -> (Gemaelde) werk)`.
- Sortieren: `.sorted(Comparator.comparingInt(Gemaelde::berechneMonatsmiete))`
- Gruppieren und summieren:
  `Collectors.groupingBy(<Schlüssel>, Collectors.summingInt(<Wert>))`

</details>

<details>
<summary>Hinweis 3 – Codeschnipsel</summary>

```java
public Map<String, Integer> monatsumsatzProKuenstler() {
    return werke.values().stream()
            .filter(werk -> /* nur vermietete */)
            .collect(Collectors.groupingBy(
                    werk -> werk.getKuenstler().getName(),
                    Collectors.summingInt(Kunstwerk::berechneMonatsmiete)));
}
```

</details>

## Bonus

Schreib `guenstigeGemaelde` einmal mit einer klassischen `for`-Schleife. Welche Version liest sich leichter?
