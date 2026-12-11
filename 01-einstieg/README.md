# 01: Dein Einstieg in die Programmierung

## Das lernst du in dieser Einheit

- Du kannst erklären, was ein Programm ist.
- Du führst ein kleines Java-Programm aus.
- Du erkennst wichtige Bestandteile des Beispiels und probierst Änderungen aus.

## Was bedeutet Programmieren?

Ein **Programm** ist eine Folge von Anweisungen, die ein Computer ausführt.
Beim **Programmieren** schreiben wir diese Anweisungen in einer
Programmiersprache auf. Dabei müssen wir genau beschreiben, was geschehen soll.

Eine Programmiersprache hat eigene Regeln, ähnlich wie eine Sprache Grammatik
hat. Java ist eine solche Programmiersprache. Unser erstes Programm soll
lediglich einen Text auf dem Bildschirm ausgeben.

## Was du benötigst

Du brauchst ein **Java Development Kit (JDK)**. Darin sind unter anderem der
Java-Compiler `javac` und der Befehl `java` enthalten. Das Beispiel verwendet
keine neuen Sprachfunktionen und funktioniert ab Java 8. Wir setzen voraus,
dass IntelliJ IDEA installiert ist. IntelliJ ist eine Entwicklungsumgebung:
Sie hilft dir beim Schreiben und Ausführen des Codes. Zusätzlich muss ein JDK
verfügbar und im Projekt ausgewählt sein; IntelliJ und das JDK sind nicht
dasselbe. Visual Studio ist ebenfalls verfügbar, wird hier aber nicht benötigt.

Für die folgenden Terminal-Befehle kannst du prüfen, ob das JDK dort
erreichbar ist:

```text
javac -version
java -version
```

Beide Befehle sollten eine Versionsnummer anzeigen. Idealerweise stammen
Compiler und Laufzeit aus derselben JDK-Installation. Falls ein Befehl nicht
gefunden wird, prüfe, ob ein JDK installiert ist und dessen Befehle im
Suchpfad des Terminals verfügbar sind. Die Einrichtung hängt vom
Betriebssystem ab; öffne nach einer Installation gegebenenfalls ein neues
Terminal.

## Das erste Programm

Die Datei [HalloWelt.java](HalloWelt.java) enthält:

```java
public class HalloWelt {
    public static void main(String[] args) {
        // Gibt den Text in einer eigenen Zeile aus.
        System.out.println("Hallo Welt!");
    }
}
```

Lies das Programm zunächst als Ganzes: Es trägt den Namen `HalloWelt` und
gibt beim Start den Text `Hallo Welt!` aus.

### In IntelliJ IDEA ausführen

1. Erstelle in IntelliJ über **File → New → Project** ein Java-Projekt.
   Wähle dabei ein JDK ab Version 8 aus. Falls keines angeboten wird, kannst
   du ein installiertes JDK auswählen oder eines über IntelliJ herunterladen.
2. Erstelle im Quellcode-Ordner `src` eine Java-Klasse namens `HalloWelt`.
   Kopiere den vollständigen Inhalt der Datei
   [HalloWelt.java](HalloWelt.java) in diese Klasse.
3. Klicke neben der `main`-Methode auf das grüne Startsymbol und wähle
   **Run 'HalloWelt.main()'**. Die Ausgabe erscheint im Ausgabefenster:

   ```text
   Hallo Welt!
   ```

Die genauen Bezeichnungen können je nach IntelliJ-Version leicht abweichen.
Falls eine Fehlermeldung zu einem fehlenden JDK erscheint, prüfe die
JDK-Auswahl in den Projekteinstellungen. Für dieses Beispiel verwende kein
Paket: Vor `public class` steht keine `package`-Zeile.

### Alternativ: Im Terminal ausführen

1. Öffne ein Terminal im Hauptordner dieses Repositories. Wechsle dann in den
   Ordner dieser Einheit:

   ```text
   cd 01-einstieg
   ```

2. Übersetze die Java-Datei:

   ```text
   javac HalloWelt.java
   ```

   Der Compiler übersetzt den Quellcode in **Bytecode** und legt die Datei
   `HalloWelt.class` an. Wenn alles funktioniert, erscheint dabei normalerweise
   keine Ausgabe.

3. Starte das Programm:

   ```text
   java HalloWelt
   ```

   Erwartete Ausgabe:

   ```text
   Hallo Welt!
   ```

Bei Schritt 3 steht keine Dateiendung hinter `HalloWelt`: Der Befehl `java`
erwartet hier den Namen der Klasse.

## Den Code verstehen

- `public class HalloWelt` legt eine **Klasse** namens `HalloWelt` fest. Eine
  Klasse ist eine grundlegende Einheit, in der Java-Code organisiert wird.
  Hier muss der Dateiname zur öffentlichen Klasse passen: `HalloWelt.java`.
- Die geschweiften Klammern `{` und `}` grenzen jeweils einen Bereich ab.
  Achte darauf, dass jede geöffnete Klammer wieder geschlossen wird.
- `public static void main(String[] args)` bezeichnet die **main-Methode**.
  Eine Methode bündelt Anweisungen. Beim Start dieses Beispiels beginnt Java
  mit den Anweisungen in `main`. Die einzelnen Wörter und `args` musst du
  jetzt noch nicht auswendig verstehen.
- `//` beginnt einen **Kommentar**. Kommentare helfen Menschen beim Lesen;
  Java führt sie nicht als Anweisung aus.
- `System.out.println("Hallo Welt!");` gibt den Text zwischen den
  Anführungszeichen aus und beendet die Ausgabe mit einem Zeilenumbruch.
  Das Semikolon `;` schließt hier die Anweisung ab.

**Quellcode** ist der für Menschen geschriebene Programmtext. Der Compiler
übersetzt ihn in Bytecode; die Java-Laufzeit führt diesen anschließend aus.

## Häufige Fragen und Stolperstellen

**Warum passiert nach `javac` scheinbar nichts?**

Eine erfolgreiche Übersetzung gibt normalerweise keinen Text aus. Starte
danach das Programm mit `java HalloWelt`.

**Warum wird die Klasse nicht gefunden?**

Prüfe, ob du dich im Ordner `01-einstieg` befindest und die Übersetzung
erfolgreich war. Gib beim Start `java HalloWelt` ohne `.java` oder `.class`
ein. Java unterscheidet Groß- und Kleinschreibung.

**Was bedeutet eine Fehlermeldung beim Übersetzen?**

Sie nennt oft eine Zeile und eine mögliche Ursache. Kontrolliere zuerst
Anführungszeichen, Klammern und Semikolon. Auch ein Fehler in der Zeile
davor kann die Meldung auslösen.

**Muss ich die `.class`-Datei bearbeiten?**

Nein. Ändere die `.java`-Datei und führe `javac HalloWelt.java` erneut aus.
Die `.class`-Datei wird dabei neu erzeugt.

## Übungen

1. Ändere den ausgegebenen Text in eine eigene Begrüßung. Übersetze und
   starte das Programm erneut.
2. Ergänze eine zweite `System.out.println`-Anweisung, die einen anderen Text
   ausgibt. Erscheinen beide Texte in getrennten Zeilen?
3. Entferne versuchsweise das Semikolon einer Ausgabeanweisung. Starte oder
   übersetze das Programm und lies die Fehlermeldung. Stelle das Semikolon
   wieder her und prüfe, ob das Programm erneut läuft.

Eine mögliche zweite Ausgabeanweisung für Übung 2 ist
`System.out.println("Ich lerne Java.");`. Sie steht innerhalb der
`main`-Methode, unter der ersten Ausgabeanweisung.

## Begriffe zum Nachschlagen

| Begriff | Kurz erklärt |
| --- | --- |
| Programm | Anweisungen, die ein Computer ausführt |
| Quellcode | Für Menschen geschriebener Programmtext |
| JDK | Werkzeugsammlung zum Entwickeln und Ausführen von Java-Programmen |
| Compiler | Werkzeug, das Java-Quellcode in Bytecode übersetzt |
| Klasse | Eine grundlegende Organisationseinheit für Java-Code |
| Methode | Benannter Bereich, der Anweisungen bündelt |
| Kommentar | Hinweis im Quellcode, der nicht ausgeführt wird |

[Zurück zur Lernpfad-Übersicht](../README.md)
