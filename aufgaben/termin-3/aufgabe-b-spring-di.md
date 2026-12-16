# Aufgabe B – Auch der Service ist jetzt ein Bean

**Zeit:** ca. 15 Minuten · **Voraussetzung:** Stand `termin-3-live-b`

`Katalog` ist bereits ein Spring-Bean, mit `@Component` markiert. Den `VermietungService` aus dem
Live-Coding baut `ArtothekApplication` aber noch von Hand: `new VermietungService(katalog)`. Das
ändern wir jetzt – auch dieser Service soll von Spring verwaltet werden.

## Was du tun sollst

1. Markiere `VermietungService` mit `@Service`.
2. Mehr ist nicht nötig: Der Konstruktor bleibt, wie er ist. Spring braucht kein `@Autowired`, wenn
   es genau einen Konstruktor gibt.

## Tests

Kopiere `tests/VermietungServiceSpringTest.java` nach `src/test/java/de/artothek/` und mach den Test
grün. Es ist der erste Test, der einen Spring-Kontext startet (`@SpringBootTest`) – das dauert beim
ersten Mal ein paar Sekunden länger als die bisherigen Tests.

## Hinweise

<details>
<summary>Hinweis 1 – Denkanstoß</summary>

Woher weiß Spring beim Start, welche Klassen es überhaupt als Bean bauen soll? Und woher weiß es,
was in den Konstruktor eines Beans hineingehört?

</details>

<details>
<summary>Hinweis 2 – Konkreter Tipp</summary>

- `@Service` kommt aus `org.springframework.stereotype.Service` – fachlich dasselbe wie
  `@Component`, nur der Name sagt mehr über die Rolle der Klasse aus.
- Spring durchsucht beim Start automatisch das Paket der `@SpringBootApplication`-Klasse (und alle
  Unterpakete) nach solchen Annotationen. `VermietungService` liegt schon im richtigen Paket.

</details>

<details>
<summary>Hinweis 3 – Codeschnipsel</summary>

```java
@Service
public class VermietungService {
    // Konstruktor unverändert
}
```

</details>

## Zum Nachdenken

`ArtothekApplication` baut `VermietungService` aktuell noch selbst mit `new`. Jetzt, wo der Service
ein Bean ist – was müsstest du in `ArtothekApplication` ändern, damit auch dort Spring die
Verdrahtung übernimmt?
