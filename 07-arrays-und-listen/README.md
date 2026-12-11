# 07: Arrays und Listen

## Das lernst du

Wenn mehrere Werte zusammengehören, ist eine Sammlung übersichtlicher als
viele einzelne Variablen. [Sammlungen.java](Sammlungen.java) zeigt ein Array
und eine Liste.

## Array: feste Anzahl von Plätzen

```java
int[] punkte = {10, 20, 30};
System.out.println(punkte[0]); // 10
punkte[1] = 25;
```

`int[]` bedeutet: ein Array aus ganzen Zahlen. Die Plätze heißen
**Indizes** und beginnen bei 0. Das Beispiel hat drei Plätze: 0, 1 und 2.
`punkte.length` liefert die Anzahl der Plätze, also 3. Nach dem Anlegen
bleibt die Länge eines Arrays gleich.

Eine Schleife kann alle Werte durchgehen:

```java
for (int i = 0; i < punkte.length; i++) {
    System.out.println(punkte[i]);
}
```

Die Bedingung ist `i < punkte.length`, nicht `<=`: Index 3 existiert hier
nicht. Ein Zugriff außerhalb des Bereichs führt zu einer
`ArrayIndexOutOfBoundsException`.

## ArrayList: veränderliche Anzahl

Eine `ArrayList` kann wachsen und kleiner werden. Dazu importieren wir
`java.util.ArrayList`. Für Zahlen verwenden wir innerhalb der spitzen
Klammern `Integer`, die zu `int` passende Objektform:

```java
ArrayList<Integer> noten = new ArrayList<Integer>();
noten.add(2);
noten.add(1);
System.out.println(noten.get(0)); // 2
```

`add` ergänzt einen Wert, `get` liest einen Platz, `size()` liefert die
aktuelle Anzahl. `noten.remove(0)` entfernt den Wert an Index 0, nicht
unbedingt den Wert 0. Eine leere Liste hat die Größe 0; dann ist auch
Index 0 nicht verfügbar.

Wenn du nur alle vorhandenen Werte lesen willst, ist eine **for-each**-
Schleife oft einfacher: `for (int note : noten)` nimmt nacheinander jede
Note aus der Liste. Zum gezielten Ändern der Liste während einer solchen
Schleife brauchst du andere Vorgehensweisen.

Das vollständige Beispiel gibt die Punktesumme `60`, die Anzahl `2` und die
Namen `Mira` und `Ali` aus.

## Übungen und Selbstkontrolle

1. Lege ein Array mit drei Temperaturen an und gib den letzten Wert aus.
   Welchen Index hat er? `2`.
2. Ergänze zwei Namen in einer `ArrayList<String>` und gib `size()` aus.
   Erwartet wird `2`.
3. Addiere alle Zahlen eines Arrays mit einer Schleife. Für `{2, 3, 5}`
   muss `10` herauskommen.

**Stolperstelle:** Arrays verwenden `length` ohne Klammern; Listen
verwenden `size()` mit Klammern. Bei beiden beginnen Indizes bei 0.

[Zur Übersicht](../README.md) · [Weiter: Klassen und Objekte](../08-klassen-und-objekte/README.md)
