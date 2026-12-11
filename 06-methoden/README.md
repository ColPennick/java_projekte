# 06: Methoden

## Das lernst du

Eine Methode fasst Anweisungen unter einem Namen zusammen. Du kannst sie
aufrufen, statt denselben Ablauf immer wieder aufzuschreiben. Das Beispiel
steht in [Methoden.java](Methoden.java).

## Eine Methode aufrufen

```java
static int verdoppeln(int zahl) {
    return zahl * 2;
}
```

Diese Methode heißt `verdoppeln`. `int zahl` ist ein **Parameter**: ein
Platz für den Wert, den die Methode beim Aufruf erhält. Das `int` vor dem
Namen sagt, welche Art von Wert zurückgegeben wird. `return` gibt das
Ergebnis an die aufrufende Stelle zurück:

```java
int ergebnis = verdoppeln(4);
System.out.println(ergebnis); // 8
```

Beim Aufruf ist `4` das **Argument**. Java führt die Methode mit diesem Wert
aus und speichert das Ergebnis `8` in `ergebnis`. Eine Methode mit `void`
gibt keinen Wert zurück; sie kann zum Beispiel nur etwas ausgeben.

Im Beispiel stehen die Methoden innerhalb derselben Klasse. `static`
erlaubt hier den direkten Aufruf aus der ebenfalls statischen `main`-Methode.
In [Einheit 08](../08-klassen-und-objekte/README.md) verwenden wir Methoden,
die zu einzelnen Objekten gehören.

## Geltungsbereich und Rückgabe

Eine Variable, die innerhalb einer Methode angelegt wird, ist außerhalb
dieser Methode nicht direkt sichtbar. Parameter gelten ebenfalls nur in
ihrer Methode. Java übergibt bei einem Aufruf eine Kopie des Werts. Bei
Objekten ist dieser Wert eine Referenz: Beide Referenzen können auf dasselbe
Objekt zeigen.

`return` beendet die Methode sofort. Bei einer Methode mit Rückgabetyp wie
`int` muss jeder mögliche Ausführungspfad einen passenden Wert zurückgeben.

Das vollständige Beispiel gibt `Hallo Mira!` und darunter `Ergebnis: 8` aus.

## Übungen und Selbstkontrolle

1. Schreibe `quadrat`, die eine ganze Zahl erhält und ihr Quadrat
   zurückgibt. `quadrat(4)` soll `16` ergeben.
2. Schreibe eine Methode mit zwei `int`-Parametern, die deren Summe
   zurückgibt. Prüfe sie mit `2` und `3`.
3. Ändere die Begrüßungsmethode so, dass sie einen Namen erhält. Was ist
   Parameter, was ist Argument?

**Stolperstelle:** `System.out.println(...)` zeigt einen Wert nur an.
Wenn eine andere Stelle mit dem Ergebnis weiterrechnen soll, muss die
Methode den Wert mit `return` zurückgeben.

[Zur Übersicht](../README.md) · [Weiter: Arrays und Listen](../07-arrays-und-listen/README.md)
