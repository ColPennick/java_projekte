# 10: Üben und Grundlagen verbinden

## Das lernst du

Du setzt Eingaben, Bedingungen, Schleifen, Methoden, Listen und
Fehlerbehandlung zusammen. Versuche die Aufgaben zuerst selbst. Die
[Beispiellösung](Lernstand.java) ist eine Möglichkeit, keine Pflichtvorlage.

## Kleine Wiederholungsaufgaben

1. **Gerade oder ungerade:** Lies eine ganze Zahl ein. Gibt `zahl % 2` den
   Rest `0`, ist sie gerade. Prüfe mit `4` und `7`.
2. **Summe:** Schreibe eine Methode, die die Zahlen von 1 bis zu einer
   übergebenen positiven Zahl addiert. Für `5` soll `15` herauskommen.
3. **Liste:** Speichere drei Namen und gib jeden Namen in einer eigenen
   Zeile aus. Probiere danach eine leere Liste.
4. **Objekt:** Erstelle eine Klasse `Buch` mit Titel und einer Methode, die
   den Titel ausgibt. Erzeuge zwei Bücher und prüfe ihre Ausgaben.

Wenn du nicht weiterkommst, sieh in den verlinkten Kapiteln der
[Übersicht](../README.md#lernweg-und-nachschlagen) nach und versuche es
anschließend erneut.

## Abschlussprojekt: Notensammlung

Schreibe ein kleines Konsolenprogramm, das Schulnoten sammelt:

1. Frage wiederholt nach einer ganzen Note von 1 bis 6. Die Eingabe `0`
   beendet die Sammlung.
2. Texte, leere Zeilen und Zahlen außerhalb von 1 bis 6 werden mit einer
   verständlichen Meldung abgelehnt. Danach fragt das Programm erneut.
3. Speichere gültige Noten in einer Liste.
4. Gib beim Beenden die Anzahl und den Durchschnitt aus. Bei keiner
   eingegebenen Note soll stattdessen eine passende Meldung erscheinen.

### So kannst du vorgehen

1. Beginne mit einer Schleife, die Eingaben bis `0` liest.
2. Wandle die Zeile in eine Zahl um und behandle eine ungültige Umwandlung.
3. Prüfe den erlaubten Bereich und ergänze gültige Werte in einer Liste.
4. Schreibe eine Methode, die die Zusammenfassung ausgibt. Vermeide eine
   Division durch null, wenn die Liste leer ist.
5. Teste nicht nur den Normalfall, sondern auch die unten stehenden Fälle.

Das Programm muss keine Daten dauerhaft speichern. Es arbeitet nur mit den
Eingaben des aktuellen Programmstarts.

### Selbstkontrolle

| Eingaben, jeweils mit Enter | Erwartung |
| --- | --- |
| `0` | Keine Noten vorhanden |
| `1`, `3`, `0` | Anzahl 2, Durchschnitt 2.0 |
| `abc`, `7`, `2`, `0` | Zwei Fehlermeldungen, danach Anzahl 1 und Durchschnitt 2.0 |
| Dateiende ohne `0` | Die bereits vorhandenen Noten werden ebenfalls ausgewertet |

Die [Beispiellösung](Lernstand.java) liest Zeilen, entfernt Leerzeichen am
Anfang und Ende und verwendet für die Summe `long`. Die Division durch
`(double) noten.size()` sorgt dafür, dass ein Durchschnitt mit Nachkommaanteil
möglich ist. Weitere Übungen: Gib die beste und schlechteste Note aus oder
zerlege das Programm in zusätzliche kleine Methoden.

**Stolperstelle:** `0` beendet die Eingabe und ist selbst keine Note. Eine
leere Liste darf bei der Durchschnittsberechnung nicht durch null geteilt
werden.

[Zur Übersicht](../README.md) · [Fehlerbehandlung wiederholen](../09-fehlerbehandlung/README.md)
