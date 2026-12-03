# Aufgabe A – Lebensdaten für Künstler

**Zeit:** ca. 15 Minuten · **Voraussetzung:** Stand `termin-1-live-a`

Die Artothek zeigt zu jedem Werk die Lebensdaten der Künstlerin oder des Künstlers, also
„August Macke (1887–1914)“ oder „Lena Lehmann (*1985)“. Im Moment nimmt unsere Klasse `Kuenstler`
aber jedes Geburtsjahr an, auch 3000, und ein Todesjahr gibt es gar nicht.

## Was du tun sollst

Erweitere die Klasse `Kuenstler`:

1. **Geburtsjahr prüfen:** Es muss zwischen 1000 und dem aktuellen Jahr liegen.
   Sonst wirft der Konstruktor eine `IllegalArgumentException`.
2. **Todesjahr ergänzen:** Ein zweiter Konstruktor `Kuenstler(String name, int geburtsjahr, Integer todesjahr)`.
   - Das Todesjahr darf nicht vor dem Geburtsjahr und nicht in der Zukunft liegen.
   - Der bisherige Konstruktor bleibt und steht für lebende Künstler.
3. **Neue Methoden:**
   - `boolean istLebend()`: `true`, wenn kein Todesjahr gesetzt ist
   - `Integer getTodesjahr()`: das Todesjahr oder `null`

## Tests

Kopiere `tests/KuenstlerTest.java` nach `src/test/java/de/artothek/` und mach alle Tests grün.

## Hinweise

<details>
<summary>Hinweis 1 – Denkanstoß</summary>

Warum steht im zweiten Konstruktor `Integer` und nicht `int`? Was soll `todesjahr` bei einer
lebenden Künstlerin enthalten?

</details>

<details>
<summary>Hinweis 2 – Konkreter Tipp</summary>

Du musst die Prüfungen nicht doppelt schreiben. Ein Konstruktor kann mit `this(...)` einen anderen
Konstruktor derselben Klasse aufrufen. Lass den kurzen Konstruktor den langen aufrufen und übergib
dabei `null` als Todesjahr. Das aktuelle Jahr bekommst du mit `java.time.Year.now().getValue()`.

</details>

<details>
<summary>Hinweis 3 – Codeschnipsel</summary>

```java
public Kuenstler(String name, int geburtsjahr) {
    this(name, geburtsjahr, null);
}

public Kuenstler(String name, int geburtsjahr, Integer todesjahr) {
    // 1. Name prüfen (wie bisher)
    // 2. Geburtsjahr prüfen
    // 3. Todesjahr prüfen, aber nur wenn es nicht null ist!
    // 4. Felder setzen
}
```

</details>

## Bonus

Passe `toString()` an: „August Macke (1887–1914)“ für Verstorbene, „Lena Lehmann (*1985)“ für Lebende.
