# 05: Schritte wiederholen mit Schleifen

## Das lernst du

Eine Schleife wiederholt Anweisungen, solange eine Bedingung erfüllt ist.
So musst du ähnliche Schritte nicht mehrfach aufschreiben. Das vollständige
Beispiel findest du in [Schleifen.java](Schleifen.java).

## Die `for`-Schleife

```java
for (int zahl = 1; zahl <= 3; zahl++) {
    System.out.println(zahl);
}
```

1. `int zahl = 1` legt den Startwert einmal fest.
2. `zahl <= 3` wird vor jedem Durchlauf geprüft. Ist das Ergebnis `false`,
   endet die Schleife.
3. Der Inhalt der Klammern wird ausgeführt.
4. `zahl++` erhöht `zahl` um 1. Danach geht es zurück zu Schritt 2.

Die Ausgabe lautet `1`, `2`, `3`, jeweils in einer eigenen Zeile. Die
Variable `zahl` ist hier nur innerhalb der Schleife verwendbar.

## Die `while`-Schleife

Bei `while` gibst du zunächst nur die Bedingung an. Der Startwert steht
davor; eine Änderung muss im Schleifenrumpf erfolgen:

```java
int rest = 3;
while (rest > 0) {
    System.out.println(rest);
    rest--;
}
```

Dies gibt `3`, `2`, `1` aus. Ist die Bedingung schon am Anfang falsch,
läuft der Rumpf kein einziges Mal. `do { ... } while (bedingung);` prüft
dagegen erst nach dem Rumpf und führt ihn mindestens einmal aus.

`break` beendet die umgebende Schleife sofort; `continue` überspringt den
Rest des aktuellen Durchlaufs und macht mit der nächsten Prüfung weiter.
Nutze beides bewusst, damit der Ablauf lesbar bleibt.

Das vollständige Beispiel gibt Folgendes aus:

```text
Zahl: 1
Zahl: 2
Zahl: 3
Summe: 6
Rest: 2
Rest: 1
```

## Übungen und Selbstkontrolle

1. Gib mit `for` die Zahlen 1 bis 5 aus.
2. Gib nur gerade Zahlen von 2 bis 10 aus. Tipp: Erhöhe mit `zahl += 2`.
3. Addiere die Zahlen 1 bis 5 in einer Variablen `summe`. Ergebnis: `15`.
4. Was passiert bei `while (rest > 0)`, wenn du `rest--` entfernst? Die
   Bedingung bleibt wahr: Es entsteht eine Endlosschleife.

**Stolperstellen:** Bei `zahl < 3` wird die 3 nicht mehr ausgegeben;
`zahl <= 3` schließt sie ein. Kontrolliere Start, Prüfung und Änderung.
Eine versehentliche Endlosschleife stoppst du im Terminal meist mit
`Strg+C` oder in IntelliJ mit dem Stoppsymbol.

[Zur Übersicht](../README.md) · [Weiter: Methoden](../06-methoden/README.md)
