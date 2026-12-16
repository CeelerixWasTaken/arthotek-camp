# Artothek – Java & Spring Boot Camp

Eine Artothek verleiht Kunstwerke: Gemälde, Skulpturen und mehr, für ein paar Euro im Monat.
Im Camp baust du Schritt für Schritt das Backend dafür, erst in reinem Java, später mit Spring Boot.

## Setup (einmalig)

1. **JDK 21 oder neuer** installieren, z. B. [Eclipse Temurin](https://adoptium.net/).
   Prüfen: `java -version`
2. **IDE** installieren: IntelliJ IDEA Community (empfohlen) oder VS Code mit dem „Extension Pack for Java“.
3. Projekt öffnen: In IntelliJ *File → Open* und den Ordner mit der `pom.xml` wählen.
4. Den Test `SetupTest` ausführen (grüner Pfeil neben der Klasse) oder im Terminal:
   ```
   mvn test
   ```
   Ist der Test grün, funktioniert dein Setup.

## Stände pro Termin

Jeder Termin hat einen fertigen Startstand als Git-Branch. Wer eine Aufgabe nicht geschafft hat,
ist trotzdem nicht abgehängt.

| Branch | Inhalt |
|---|---|
| `termin-1-start` | Leeres Projekt, Aufgabenblätter für Termin 1 |
| `termin-1-live-a` | Stand nach dem ersten Live-Coding (Künstler, Status) |
| `termin-1-live-b` | Stand nach dem zweiten Live-Coding (Kunstwerk, Gemälde) |
| `termin-2-start` | Lösung von Termin 1, Aufgabenblätter für Termin 2 |
| `termin-2-live-a` | Stand nach dem ersten Live-Coding (Katalog mit Map) |
| `termin-2-live-b` | Stand nach dem zweiten Live-Coding (Streams, Optional) |
| `termin-3-start` | Lösung von Termin 2, Aufgabenblätter für Termin 3 |
| `termin-3-live-a` | Stand nach dem ersten Live-Coding (eigene Exception, Record `Vermietung`) |
| `termin-3-live-b` | Stand nach dem zweiten Live-Coding (Brücke zu Spring Boot) |

Wechseln mit `git switch <branch>`. Eigene Änderungen vorher sichern:
`git stash` oder `git commit -am "mein Stand"`.

## Aufgaben

Die Aufgaben liegen unter `aufgaben/termin-X/`. Zu jeder Aufgabe gibt es Tests in
`aufgaben/termin-X/tests/`. So arbeitest du damit:

1. Test-Datei nach `src/test/java/de/artothek/` kopieren.
2. Das Projekt kompiliert jetzt nicht mehr oder die Tests sind rot. Das ist Absicht: Die Tests
   beschreiben, was dein Code können soll.
3. Code schreiben, bis alle Tests grün sind.
