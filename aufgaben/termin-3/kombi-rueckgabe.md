# Kombi-Aufgabe – Rückgabe, Verlängerung und eine Säumnisgebühr (Hausaufgabe)

**Zeit:** ca. 30–45 Minuten · **Voraussetzung:** Stand `termin-3-live-b`

Nicht jeder Kunde gibt pünktlich zurück, und manche wollen ihr Werk lieber noch zwei Wochen länger
behalten. Beides bildest du jetzt ab: die Verlängerung einer Vermietung und die Rückgabe mit
Säumnisgebühr, wenn es zu spät wird.

## Teil 1 – Verlängerung

`Vermietung` ist eine Record – unveränderlich. Eine Verlängerung kann die bestehende Vermietung also
nicht verändern, sie muss eine *neue* liefern.

- **`Vermietung verlaengern(LocalDate neuesBis)`** in `Vermietung`: liefert eine neue Vermietung mit
  demselben Werk, Kunden und Beginn, aber dem neuen Enddatum.
- `neuesBis` muss nach dem bisherigen `bis` liegen, sonst `IllegalArgumentException`.

## Teil 2 – Rückgabe mit Säumnisgebühr

- **`BigDecimal zurueckgeben(Vermietung vermietung, LocalDate tatsaechlichesDatum)`** in
  `VermietungService`:
  - gibt das Werk zurück (`vermietung.werk().zurueckgeben()`)
  - liegt `tatsaechlichesDatum` nach `vermietung.bis()`: Säumnisgebühr von 5 € pro Tag Verspätung,
    als `BigDecimal`
  - sonst: `0.00`

## Tests

Kopiere `tests/VermietungKombiTest.java` nach `src/test/java/de/artothek/` und mach alle Tests grün.

## Hinweise

<details>
<summary>Hinweis 1 – Denkanstoß</summary>

Teil 1: Eine Record-Komponente kannst du nicht nachträglich ändern. Was brauchst du stattdessen, um
„dieselbe Vermietung, aber mit neuem Enddatum" zu bekommen?

Teil 2: Wie berechnest du „wie viele Tage zu spät"? Was, wenn die Rückgabe pünktlich oder zu früh
erfolgt – darf das Ergebnis negativ werden?

</details>

<details>
<summary>Hinweis 2 – Konkreter Tipp</summary>

- Teil 1: Ein Record-Konstruktor ist ein ganz normaler Konstruktor. `new Vermietung(...)` mit den
  alten Werten und dem neuen `bis` reicht.
- Teil 2: `ChronoUnit.DAYS.between(vermietung.bis(), tatsaechlichesDatum)` ist negativ oder null, wenn
  rechtzeitig zurückgegeben wurde. Prüfe das, bevor du multiplizierst.

</details>

<details>
<summary>Hinweis 3 – Codeschnipsel</summary>

```java
public BigDecimal zurueckgeben(Vermietung vermietung, LocalDate tatsaechlichesDatum) {
    vermietung.werk().zurueckgeben();
    long tageZuSpaet = ChronoUnit.DAYS.between(vermietung.bis(), tatsaechlichesDatum);
    if (tageZuSpaet <= 0) {
        return BigDecimal.ZERO.setScale(2);
    }
    return /* Säumnisgebühr pro Tag */.multiply(BigDecimal.valueOf(tageZuSpaet));
}
```

</details>

## Zum Nachdenken

Was, wenn ein Kunde viel zu früh zurückgibt – sollte es dafür eine Rückerstattung geben? Und falls
ja: woher weiß `zurueckgeben` dann, was der Kunde ursprünglich schon bezahlt hat?
