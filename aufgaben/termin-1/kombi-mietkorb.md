# Kombi-Aufgabe – Der Mietkorb (Hausaufgabe)

**Zeit:** ca. 30–45 Minuten · **Voraussetzung:** Stand `termin-1-live-b`

Kunden mieten selten nur ein einzelnes Bild. Oft kommt Zubehör dazu, etwa eine Bilderleuchte oder eine
Staffelei. Zubehör ist kein Kunstwerk: Es hat keinen Künstler und keinen Titel. Vermieten kann man es
aber trotzdem. Genau dafür gibt es das Interface `Vermietbar`.

## Was du tun sollst

### Teil 1 – Zubehör

Lege die Klasse `Zubehoer` an, die `Vermietbar` implementiert:

- Konstruktor `Zubehoer(String bezeichnung, int monatsmiete)`
- Leere Bezeichnung oder negative Miete führt zu einer `IllegalArgumentException`.

### Teil 2 – Mietkorb

Lege die Klasse `Mietkorb` an:

- `void hinzufuegen(Vermietbar position)`: legt eine Position in den Korb
- `int gesamtmiete()`: Summe der Monatsmieten aller Positionen
- `int anzahlPositionen()`

### Teil 3 – Nur Verfügbares

Ein Kunstwerk, das gerade vermietet ist oder restauriert wird, darf nicht in den Korb.
`hinzufuegen` wirft dann eine `IllegalArgumentException`. Zubehör ist immer verfügbar.

## Tests

Kopiere `../../src/test/java/de/artothek/MietkorbTest.java` nach `src/test/java/de/artothek/` und mach alle Tests grün.

## Hinweise

<details>
<summary>Hinweis 1 – Denkanstoß</summary>

Welchen Typ muss die Liste im Mietkorb haben, damit Gemälde *und* Zubehör hineinpassen?
Und muss `gesamtmiete()` wissen, was für eine Position gerade vor ihm liegt?

</details>

<details>
<summary>Hinweis 2 – Konkreter Tipp</summary>

- `List<Vermietbar> positionen = new ArrayList<>();`
- Für Teil 3 musst du herausfinden, ob eine Position ein `Kunstwerk` ist. Das geht mit `instanceof`.
  Seit Java 16 kannst du dabei direkt eine Variable einführen:
  `if (position instanceof Kunstwerk werk) { ... werk.getStatus() ... }`

</details>

<details>
<summary>Hinweis 3 – Codeschnipsel</summary>

```java
public int gesamtmiete() {
    int summe = 0;
    for (Vermietbar position : positionen) {
        summe += position.berechneMonatsmiete();
    }
    return summe;
}
```

</details>

## Zum Nachdenken

In Teil 3 fragst du mit `instanceof` nach dem konkreten Typ. Eigentlich wollten wir das mit
Polymorphie doch vermeiden. Wie könnte man das Interface `Vermietbar` erweitern, sodass der Mietkorb
`instanceof` gar nicht braucht? Bring deine Idee zum nächsten Termin mit.
