# 09: Fehler erkennen und behandeln

## Das lernst du

Fehler können schon beim Übersetzen oder erst beim Ausführen auftreten.
Manche Eingaben sind vorhersehbar ungültig. Mit
[EingabePruefen.java](EingabePruefen.java) fangen wir eine solche Situation
ab und geben eine verständliche Meldung aus.

## Drei Arten von Problemen

- **Übersetzungsfehler:** Java kann den Code nicht übersetzen, etwa wegen
  eines fehlenden Semikolons. Das Programm startet nicht.
- **Laufzeitfehler:** Während der Ausführung tritt ein Problem auf, zum
  Beispiel wenn `"abc"` in eine ganze Zahl umgewandelt werden soll.
- **Logikfehler:** Das Programm läuft, macht aber nicht das Gewünschte, etwa
  weil eine Summe mit dem falschen Wert berechnet wird. Beispiele mit
  bekannten erwarteten Ergebnissen helfen beim Finden.

Eine **Exception** ist ein Objekt, das ein aufgetretenes Problem beschreibt.
Wird sie nicht behandelt, beendet Java den betroffenen Ablauf und zeigt
normalerweise eine Fehlermeldung samt Aufrufliste, den Stacktrace.

## `try` und `catch`

```java
try {
    int zahl = Integer.parseInt(eingabe);
    System.out.println(zahl);
} catch (NumberFormatException fehler) {
    System.out.println("Bitte eine ganze Zahl eingeben.");
}
```

Java versucht den Code im `try`-Block. Kann `parseInt` den Text nicht als
`int` lesen, entsteht eine `NumberFormatException`. Dann überspringt Java den
Rest des `try`-Blocks und führt den passenden `catch`-Block aus. Andere
Fehlertypen werden hier nicht abgefangen. Ein `finally`-Block kann zusätzlich
Code enthalten, der beim Verlassen von `try` ausgeführt wird, etwa zum
Aufräumen.

Starte das vollständige Beispiel einmal mit `42` und einmal mit `abc`.
Bei `42` wird die Zahl ausgegeben; bei `abc` erscheint die verständliche
Meldung. Auch zu große Zahlen und leere Eingaben führen hier zur Meldung.
Bei Dateiende ohne Eingabe meldet das Beispiel das ebenfalls.

## Übungen und Selbstkontrolle

1. Probiere `-5`, eine leere Zeile und eine zu große Zahl. Welche Eingaben
   lassen sich als `int` lesen?
2. Ergänze nach erfolgreicher Umwandlung eine Prüfung: Die Zahl soll
   zwischen 1 und 10 liegen. Eine Zahl außerhalb dieses Bereichs ist zwar
   eine gültige Zahl, aber für diese Aufgabe keine gültige Eingabe.
3. Erkläre den Unterschied zwischen einem fehlenden Semikolon und der
   Eingabe `abc`. Das erste verhindert die Übersetzung, das zweite ist hier
   ein Problem zur Laufzeit.

**Stolperstellen:** Fange nur die Fehler ab, mit denen du sinnvoll umgehen
kannst, und verschweige sie nicht. `try`/`catch` ersetzt keine Prüfung
fachlicher Regeln. Lies bei unerwarteten Fehlern die Meldung und die
angegebene Stelle, statt sie einfach zu ignorieren.

[Zur Übersicht](../README.md) · [Weiter: Abschlussaufgaben](../10-abschluss/README.md)
