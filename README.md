# Programmieren mit Java lernen

Dieser Lernpfad vermittelt Grundlagen der Programmierung und der Sprache Java
in kleinen Schritten. Er richtet sich an Einsteigerinnen und Einsteiger,
insbesondere im Rahmen einer Umschulung zur Fachinformatikerin oder zum
Fachinformatiker. Die Erklärungen sollen auch später als Nachschlagehilfe dienen.

## Was ist Java?

Java ist eine Programmiersprache. Mit ihr schreiben wir Anweisungen, zum
Beispiel für Programme auf einem Computer, auf einem Server oder in einer App.

- **Eine Sprache mit festen Regeln:** Java achtet unter anderem darauf, welche
  Art von Wert du verwendest. Eine Zahl und ein Text werden zum Beispiel
  unterschiedlich behandelt.
- **Auf verschiedenen Systemen nutzbar:** Ein Compiler übersetzt den
  Java-Code in eine Zwischenform, den Bytecode. Eine passende Java-Laufzeit
  führt diesen auf dem jeweiligen Betriebssystem aus. Das gleiche Programm
  kann so auf verschiedenen Systemen laufen; Dateien, Betriebssystemfunktionen
  oder andere Abhängigkeiten können trotzdem Anpassungen erfordern.
- **Arbeit mit Klassen und Objekten:** In Java kannst du zusammengehörige
  Daten und Anweisungen ordnen. Wie das genau funktioniert, lernen wir später
  Schritt für Schritt.

Java und JavaScript sind trotz ähnlicher Namen unterschiedliche
Programmiersprachen.

## So nutzt du den Lernpfad

Arbeite die Einheiten möglichst der Reihe nach durch. Lies die Erklärungen,
probiere die Beispiele selbst aus und bearbeite die Übungen. Fehler gehören zum
Lernen: Lies eine Fehlermeldung in Ruhe und vergleiche deinen Code mit dem
Beispiel.

## Lernweg und Nachschlagen

| Einheit | Inhalt |
| --- | --- |
| [01: Einstieg](01-einstieg/README.md) | Programmieren, Java und das erste Programm |
| [02: Variablen und Operatoren](02-variablen-und-operatoren/README.md) | Werte, Datentypen, Rechnen und Vergleichen |
| [03: Ein- und Ausgabe](03-ein-und-ausgabe/README.md) | Text ausgeben und Eingaben lesen |
| [04: Bedingungen](04-bedingungen/README.md) | Entscheidungen mit `if` und `else` |
| [05: Schleifen](05-schleifen/README.md) | Schritte mit `for` und `while` wiederholen |
| [06: Methoden](06-methoden/README.md) | Schritte benennen und Ergebnisse zurückgeben |
| [07: Arrays und Listen](07-arrays-und-listen/README.md) | Mehrere Werte speichern und durchgehen |
| [08: Klassen und Objekte](08-klassen-und-objekte/README.md) | Daten und Verhalten zusammenfassen |
| [09: Fehlerbehandlung](09-fehlerbehandlung/README.md) | Fehlermeldungen verstehen und Eingaben prüfen |
| [10: Abschluss](10-abschluss/README.md) | Wiederholungsaufgaben und kleines Projekt |

Jede Einheit enthält ein ausführbares Java-Beispiel, Übungen und Hinweise zu
häufigen Fehlern. Die Kapitel bauen aufeinander auf; zum Nachschlagen kannst
du einzelne Themen direkt über die Tabelle öffnen.

### Kleiner Ausblick: Was macht eine Schleife?

Eine Schleife wiederholt Schritte, damit du sie nicht mehrfach aufschreiben
musst. Dieses Beispiel gibt die Zahlen 1 bis 3 aus:

```java
// Beginne bei 1 und wiederhole die Ausgabe, solange die Zahl höchstens 3 ist.
for (int zahl = 1; zahl <= 3; zahl++) {
    System.out.println(zahl);
}
```

`zahl` beginnt bei 1. Nach jeder Ausgabe erhöht `zahl++` die Zahl um 1.
Vor jeder Wiederholung prüft Java `zahl <= 3`. Bei 4 ist das nicht mehr
erfüllt und die Schleife endet. Die Ausgabe steht also in drei Zeilen: `1`,
`2`, `3`. Das Beispiel gehört zum Ausführen in eine Methode, etwa `main`;
Schleifen werden in [Einheit 05](05-schleifen/README.md) ausführlich behandelt.

## Voraussetzungen

Für den Anfang sind keine Programmierkenntnisse nötig. Um das Beispiel selbst
auszuführen, benötigst du ein Java Development Kit (JDK). Wir gehen davon aus,
dass IntelliJ IDEA installiert ist; darin kannst du Java-Code schreiben und
ausführen. Visual Studio ist ebenfalls verfügbar, wird für den Einstieg aber
nicht benötigt. Alternativ kannst du einen Texteditor und ein Terminal nutzen.
Die [erste Einheit](01-einstieg/README.md) erklärt die nötigen Schritte.

## Beispiele ausführen

Alle Beispiele verwenden Java-Sprachfunktionen ab Java 8 und benötigen keine
zusätzlichen Bibliotheken. Wähle in IntelliJ für dein Java-Projekt ein JDK ab
Version 8. Erstelle für ein Beispiel eine Java-Klasse mit demselben Namen
wie die jeweilige Datei, kopiere deren Inhalt hinein und starte die
`main`-Methode. Die genauen Schritte stehen in
[Einheit 01](01-einstieg/README.md#in-intellij-idea-ausführen).

Alternativ öffne ein Terminal im jeweiligen Kapitelordner und verwende den
Dateinamen des Beispiels, zum Beispiel:

```text
javac Variablen.java
java Variablen
```

Diese beiden Befehle gelten für das Beispiel im Ordner
`02-variablen-und-operatoren`. Bei den anderen Beispielen ersetzt du
`Variablen` durch den jeweiligen Dateinamen ohne `.java`. Einige Programme
warten auf deine Eingabe; bestätige sie mit Enter.

## Begriffe schnell finden

| Begriff | Erklärung | Mehr dazu |
| --- | --- | --- |
| Variable / Datentyp | Benannter Wert und seine Art | [Einheit 02](02-variablen-und-operatoren/README.md) |
| Bedingung | Prüfung mit dem Ergebnis wahr oder falsch | [Einheit 04](04-bedingungen/README.md) |
| Schleife | Wiederholt Anweisungen nach einer Regel | [Einheit 05](05-schleifen/README.md) |
| Methode | Benannter Ablauf, der aufgerufen werden kann | [Einheit 06](06-methoden/README.md) |
| Array / Liste | Mehrere zusammengehörige Werte | [Einheit 07](07-arrays-und-listen/README.md) |
| Klasse / Objekt | Bauplan und einzelnes Exemplar | [Einheit 08](08-klassen-und-objekte/README.md) |
| Exception | Meldung eines Problems während der Ausführung | [Einheit 09](09-fehlerbehandlung/README.md) |
