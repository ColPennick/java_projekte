# 04: Entscheidungen mit Bedingungen

## Das lernst du

Ein Programm kann abhängig von einer Bedingung unterschiedliche Anweisungen
ausführen. Probiere [Entscheidung.java](Entscheidung.java) aus.

## Wenn, sonst wenn, sonst

`if` bedeutet „wenn“: Der Code zwischen den Klammern wird nur ausgeführt,
wenn die Bedingung `true` ist. Mit `else if` prüfst du eine weitere
Bedingung, mit `else` fängst du alle übrigen Fälle ab.

```java
if (punkte >= 90) {
    System.out.println("Sehr gut");
} else if (punkte >= 50) {
    System.out.println("Bestanden");
} else {
    System.out.println("Weiter ueben");
}
```

Java prüft von oben nach unten. Bei `95` wird nur „Sehr gut“ ausgegeben,
obwohl auch `95 >= 50` wahr ist. Bei `50` erscheint „Bestanden“, bei `49`
„Weiter ueben“. Eine Bedingung liefert immer `true` oder `false`; Vergleiche
kennst du bereits aus [Einheit 02](../02-variablen-und-operatoren/README.md).

## Bedingungen verbinden

- `&&`: Beide Bedingungen müssen wahr sein, etwa `alter >= 18 && hatTicket`.
- `||`: Mindestens eine Bedingung muss wahr sein.
- `!`: Kehrt einen Wahrheitswert um: Aus `true` wird `false`.

Java prüft bei `&&` und `||` nur weiter, wenn das Ergebnis noch nicht
feststeht. Klammern können zeigen, was zusammengehört.

Das vollständige Beispiel gibt mit den vorgegebenen Werten
`Zutritt erlaubt` aus. Ändere im Beispiel Alter und Ticketstatus und prüfe
die Ausgabe erneut.

## Übungen und Selbstkontrolle

1. Prüfe, ob eine Zahl positiv, negativ oder null ist. Denke an alle drei
   Fälle.
2. Bei 18 Jahren und `hatTicket = false`: Ist Zutritt erlaubt? Nein, denn
   bei `&&` müssen beide Bedingungen erfüllt sein.
3. Vergleiche einen eingegebenen Text mit `"ja"`. Nutze
   `eingabe.equals("ja")`; für Textinhalte ist `==` nicht die richtige Wahl.

**Stolperstellen:** `=` weist zu, `==` vergleicht einfache Werte. Bei
`else if` ist die Reihenfolge wichtig: Prüfst du `punkte >= 50` zuerst,
erreichen auch 90 Punkte diesen Zweig statt eines späteren `>= 90`-Zweigs.
Setze geschweifte Klammern auch bei kurzen Zweigen, damit klar bleibt, was
zusammengehört.

[Zur Übersicht](../README.md) · [Weiter: Schleifen](../05-schleifen/README.md)
