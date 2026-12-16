# Aufgabe A – Taggenau abrechnen

**Zeit:** ca. 15 Minuten · **Voraussetzung:** Stand `termin-3-live-a`

Ein Kunde mietet ein Gemälde nicht für einen vollen Monat, sondern nur für zwei Wochen. Die Artothek
will trotzdem fair abrechnen: anteilig nach Tagen, nicht aufgerundet auf den vollen Monat. Und auf
keinen Fall mit `double` – ihr erinnert euch an `0.1 + 0.2`.

## Was du tun sollst

Ergänze die Record `Vermietung` um zwei Methoden:

1. **`long tage()`**: Anzahl Tage zwischen `von` und `bis`.
2. **`BigDecimal gesamtmiete()`**: ruft die fertige Hilfsmethode `Mietrechner.anteiligeMiete(...)` auf
   und übergibt die Monatsmiete des Werks sowie die Anzahl Tage.

## Tests

Kopiere `tests/VermietungTest.java` nach `src/test/java/de/artothek/` und mach alle Tests grün.

## Hinweise

<details>
<summary>Hinweis 1 – Denkanstoß</summary>

`Mietrechner.anteiligeMiete(...)` ist bereits fertig und rechnet kaufmännisch gerundet mit
`BigDecimal`. Deine Aufgabe ist nicht, diese Rechnung selbst zu bauen, sondern die richtigen Werte
hineinzugeben.

</details>

<details>
<summary>Hinweis 2 – Konkreter Tipp</summary>

- Tage zählen: `ChronoUnit.DAYS.between(von, bis)`
- Die Monatsmiete eines Werks bekommst du über `werk.berechneMonatsmiete()`.
- Schau dir die Signatur von `Mietrechner.anteiligeMiete` an, bevor du sie aufrufst.

</details>

<details>
<summary>Hinweis 3 – Codeschnipsel</summary>

```java
public long tage() {
    return ChronoUnit.DAYS.between(von, bis);
}

public BigDecimal gesamtmiete() {
    return Mietrechner.anteiligeMiete(/* Monatsmiete */, /* Tage */);
}
```

</details>

## Zum Nachdenken

`Mietrechner` rechnet pauschal mit 30 Tagen pro Monat. Im Februar hat der Monat nur 28 Tage – wird die
Miete dadurch günstiger oder teurer als „fair"? Bring deine Einschätzung zum nächsten Termin mit.
