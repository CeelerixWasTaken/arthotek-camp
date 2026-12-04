# Kombi-Aufgabe – Katalog-Funktionen und ein Mietkorb ohne instanceof (Hausaufgabe)

**Zeit:** ca. 30–45 Minuten · **Voraussetzung:** Stand `termin-2-live-b`

## Teil 1 – Verfügbarkeit als Teil des Vertrags

Erinnerst du dich an die Denkfrage aus Termin 1? Der Mietkorb fragt mit `instanceof`, ob eine
Position ein Kunstwerk ist. Das reparieren wir jetzt.

- Gib dem Interface `Vermietbar` eine **default-Methode** `boolean istVerfuegbar()`, die `true` liefert.
- `Kunstwerk` überschreibt sie: verfügbar, wenn der Status vermietbar ist.
- `Mietkorb.hinzufuegen` fragt nur noch `position.istVerfuegbar()`, ohne `instanceof`.

Die Tests aus Termin 1 (`MietkorbTest`) müssen danach weiter grün sein.

## Teil 2 – Zwei neue Katalog-Funktionen

- **`Optional<Kunstwerk> teuerstesVerfuegbares()`**: das verfügbare Werk mit der höchsten
  Monatsmiete, oder ein leeres `Optional`, wenn nichts verfügbar ist.
- **`List<Kunstwerk> suche(String text)`**: alle Werke, deren Titel `text` enthält,
  ohne Rücksicht auf Groß- und Kleinschreibung, alphabetisch nach Titel sortiert.

## Tests

Kopiere `tests/KatalogKombiTest.java` nach `src/test/java/de/artothek/` und mach alle Tests grün.

## Hinweise

<details>
<summary>Hinweis 1 – Denkanstoß</summary>

Eine `default`-Methode in einem Interface hat einen Rumpf. Alle Klassen, die das Interface
implementieren, bekommen sie geschenkt und können sie überschreiben, so wie bei einer Oberklasse.

</details>

<details>
<summary>Hinweis 2 – Konkreter Tipp</summary>

- `.max(Comparator.comparingInt(...))` liefert schon ein `Optional`.
- Für die Suche beide Seiten mit `toLowerCase()` vergleichen und mit `contains` prüfen.
- Sortieren nach Text: `Comparator.comparing(Kunstwerk::getTitel)`

</details>

<details>
<summary>Hinweis 3 – Codeschnipsel</summary>

```java
public interface Vermietbar {
    String getBezeichnung();
    int berechneMonatsmiete();

    default boolean istVerfuegbar() {
        return true;
    }
}
```

</details>

## Zum Nachdenken

`HashMap` liefert die Werke in einer scheinbar zufälligen Reihenfolge. Welche andere `Map` würde
die Reihenfolge beibehalten, in der die Werke hinzugefügt wurden?
