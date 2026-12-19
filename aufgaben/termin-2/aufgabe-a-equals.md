# Aufgabe A – Jeder Künstler nur einmal

**Zeit:** ca. 15 Minuten · **Voraussetzung:** Stand `termin-2-live-a`

Die Artothek will auf ihrer Website eine Liste aller Künstlerinnen und Künstler zeigen, deren Werke
im Katalog sind. Jede Person soll dabei genau einmal vorkommen. Ein `Set` klingt perfekt dafür,
aber probier es aus: Zwei `Kuenstler`-Objekte mit gleichem Namen und Geburtsjahr landen beide im Set.

## Was du tun sollst

1. **`equals` und `hashCode` in `Kuenstler`:** Zwei Künstler sind gleich, wenn Name und Geburtsjahr
   übereinstimmen.
2. **`Set<Kuenstler> alleKuenstler()` in `Katalog`:** liefert alle Künstler, deren Werke im Katalog
   sind, jeden nur einmal.

## Tests

Kopiere `../../src/test/java/de/artothek/KuenstlerEqualsTest.java` nach `src/test/java/de/artothek/` und mach alle Tests grün.

## Hinweise

<details>
<summary>Hinweis 1 – Denkanstoß</summary>

Woher weiß ein `HashSet`, ob ein Element schon drin ist? Es fragt nicht nur `equals`.
Welche Methode benutzt es zuerst, um überhaupt die richtige Stelle zu finden?

</details>

<details>
<summary>Hinweis 2 – Konkreter Tipp</summary>

- `equals(Object o)` bekommt ein `Object`. Prüfe zuerst, ob `o` überhaupt ein `Kuenstler` ist.
  Mit `if (!(o instanceof Kuenstler other)) return false;` bekommst du gleich eine Variable vom richtigen Typ.
- Strings vergleichst du mit `equals`, nicht mit `==`.
- Für `hashCode` gibt es `java.util.Objects.hash(...)`. Nimm genau die Felder, die du auch in `equals` vergleichst.
- Deine IDE kann beides generieren. Probier das ruhig aus, aber verstehe, was sie erzeugt.

</details>

<details>
<summary>Hinweis 3 – Codeschnipsel</summary>

```java
@Override
public boolean equals(Object o) {
    if (this == o) {
        return true;
    }
    if (!(o instanceof Kuenstler other)) {
        return false;
    }
    return /* Geburtsjahr und Name vergleichen */;
}

@Override
public int hashCode() {
    return Objects.hash(/* dieselben Felder */);
}
```

</details>

## Zum Ausprobieren

Lösche `hashCode()` kurz wieder und lass die Tests laufen. Welche werden rot, und warum?
