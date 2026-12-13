# Aufgabe B – Skulpturen

**Zeit:** ca. 15 Minuten · **Voraussetzung:** Stand `termin-1-live-b`

Die Artothek nimmt Skulpturen ins Programm. Schwere Skulpturen brauchen beim Transport zwei Leute
und eine Sackkarre. Deshalb kostet jede Skulptur **ab 50 kg** einen Transportaufschlag von **25 €**
im Monat.

## Was du tun sollst

Lege die Klasse `Skulptur` an. Sie ist ein `Kunstwerk`, genau wie `Gemaelde`.

1. **Konstruktor:** `Skulptur(String inventarnummer, String titel, Kuenstler kuenstler, int grundmiete, int gewichtKg)`
   - Das Gewicht muss größer als 0 sein, sonst `IllegalArgumentException`.
2. **Werkart:** `getWerkart()` liefert `"Skulptur"`.
3. **Miete:** `berechneMonatsmiete()` liefert die Grundmiete, ab 50 kg plus 25 €.
4. **Getter:** `int getGewichtKg()`

## Tests

Kopiere `../../src/test/java/de/artothek/SkulpturTest.java` nach `src/test/java/de/artothek/` und mach alle Tests grün.

## Hinweise

<details>
<summary>Hinweis 1 – Denkanstoß</summary>

Schau dir `Gemaelde` an. Was davon brauchst du genauso, was ist bei der Skulptur anders?
Was erbt `Skulptur` von `Kunstwerk` geschenkt, ohne dass du es selbst schreiben musst?

</details>

<details>
<summary>Hinweis 2 – Konkreter Tipp</summary>

- `extends Kunstwerk`, und die erste Zeile im Konstruktor ist `super(...)` mit den vier gemeinsamen Werten.
- Für die Miete musst du die Grundmiete nicht selbst speichern. `super.berechneMonatsmiete()` liefert sie dir.
- Lies die Anforderung genau: *ab* 50 kg. Ist 50 kg schon schwer?

</details>

<details>
<summary>Hinweis 3 – Codeschnipsel</summary>

```java
public class Skulptur extends Kunstwerk {

    private final int gewichtKg;

    public Skulptur(String inventarnummer, String titel, Kuenstler kuenstler, int grundmiete,
                    int gewichtKg) {
        super(inventarnummer, titel, kuenstler, grundmiete);
        // Gewicht prüfen und speichern
    }

    @Override
    public int berechneMonatsmiete() {
        int miete = super.berechneMonatsmiete();
        // Aufschlag?
        return miete;
    }

    // getWerkart() und getGewichtKg() fehlen noch
}
```

</details>

## Bonus

Ergänze in `ArtothekApp` eine Skulptur im Katalog und starte die App. Musst du an der Schleife,
die alle Werke ausgibt, etwas ändern? Warum nicht?
