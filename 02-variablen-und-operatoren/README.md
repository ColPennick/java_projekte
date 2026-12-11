# 02: Variablen, Datentypen und Operatoren

## Das lernst du

Du speicherst Werte unter einem Namen, rechnest mit ihnen und verstehst
einfache Vergleiche. Das vollständige Beispiel steht in
[Variablen.java](Variablen.java).

## Werte speichern und ändern

Eine Variable ist ein benannter Platz für einen Wert. So kannst du denselben
Wert später wiederverwenden oder ändern:

```java
int alter = 25;
alter = alter + 1;
```

`int` beschreibt hier die Art des Werts: eine ganze Zahl. `alter` ist der
Name. Mit `=` wird der Wert rechts berechnet und links gespeichert. Nach der
zweiten Zeile enthält `alter` die Zahl 26. Das zweite `=` bedeutet also
**zuweisen**, nicht mathematische Gleichheit.

| Typ | Beispiel | Verwendung |
| --- | --- | --- |
| `int` | `42`, `-3` | Ganze Zahlen in einem begrenzten Bereich |
| `double` | `2.5` | Kommazahlen; Java schreibt den Dezimalpunkt als Punkt |
| `boolean` | `true`, `false` | Wahr oder falsch |
| `char` | `'A'` | Ein einzelnes Zeichen in einfachen Anführungszeichen |
| `String` | `"Hallo"` | Text in doppelten Anführungszeichen |

`String` ist eine Klasse, die Text darstellt; `int`, `double`, `boolean` und
`char` sind einfache Datentypen. Es gibt weitere Typen, etwa `long` für
größere ganze Zahlen. Ein `int` kann nicht beliebig groß werden: Bei
Überschreitung seines Wertebereichs kann das Ergebnis überlaufen.

## Rechnen und vergleichen

`+`, `-`, `*`, `/` und `%` stehen für Addition, Subtraktion, Multiplikation,
Division und den Rest einer Division. Wie in der Mathematik gilt Punkt vor
Strich; Klammern helfen beim Verdeutlichen.

Bei zwei `int`-Werten liefert `/` eine ganze Zahl: `7 / 2` ergibt `3`, nicht
`3.5`. Mit mindestens einem `double`, etwa `7.0 / 2`, ergibt sich `3.5`.
`7 % 2` ergibt den Rest `1`. `double` ist für viele Berechnungen praktisch,
stellt aber nicht jede Dezimalzahl exakt dar. Für Geldbeträge verwende nicht
blind `double`; ein möglicher Ansatz sind ganze Cent-Beträge.

Vergleiche liefern `true` oder `false`: `==` bedeutet gleich, `!=` ungleich,
`<` kleiner, `<=` kleiner oder gleich, `>` größer und `>=` größer oder
gleich. Verwechsle `==` nicht mit der Zuweisung `=`. Bei Texten prüfst du den
Inhalt mit `text.equals("Hallo")`, nicht mit `==`. Vergleiche werden in
[Bedingungen](../04-bedingungen/README.md) besonders nützlich.

## Beispiel ausführen

Starte [Variablen.java](Variablen.java) wie in
[Einheit 01](../01-einstieg/README.md#alternativ-im-terminal-ausführen)
beschrieben. Erwartete Ausgabe:

```text
Mira ist 26 Jahre alt.
Ganze Division: 3
Kommazahl: 3.5
Rest: 1
Volljaehrig: true
```

Der `+`-Operator verbindet hier auch Text: Sobald Java an dieser Stelle Text
verknüpft, wird der andere Wert dafür als Text dargestellt.

## Übungen und Selbstkontrolle

1. Ändere Name und Alter. Welcher Wert erscheint nach `alter = alter + 1`?
2. Berechne `10 % 3` und `10.0 / 4`. Ergebnis: `1` und `2.5`.
3. Lege eine `boolean`-Variable an, die prüft, ob das Alter mindestens 18
   beträgt. Was ändert sich bei 17 und 18?

**Stolperstelle:** Eine lokale Variable muss einen Wert erhalten, bevor du
sie liest. Schreibe zum Beispiel `int punkte = 0;` statt nur `int punkte;`
und einer anschließenden Ausgabe.

[Zur Übersicht](../README.md) · [Weiter: Ein- und Ausgabe](../03-ein-und-ausgabe/README.md)
