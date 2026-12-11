# 08: Klassen und Objekte

## Das lernst du

Eine **Klasse** beschreibt, welche Daten und Fähigkeiten zusammengehören.
Ein **Objekt** ist ein einzelnes Exemplar dieser Klasse. So können mehrere
Konten nach demselben Bauplan jeweils ihren eigenen Kontostand haben. Das
vollständige Beispiel steht in [Objekte.java](Objekte.java).

## Vom Bauplan zum Objekt

Im Beispiel beschreibt `Konto` einen einfachen Kontostand in ganzen Cent.
Die Variable `guthabenCent` gehört zu jedem einzelnen Konto und heißt
**Feld**. `einzahlen` und `gibGuthabenCent` sind Methoden des Kontos.

```java
Konto erstesKonto = new Konto();
erstesKonto.einzahlen(250);
System.out.println(erstesKonto.gibGuthabenCent()); // 250
```

`new Konto()` erstellt ein Objekt. Der Punkt in
`erstesKonto.einzahlen(250)` ruft die Methode auf genau diesem Objekt auf.
Ein weiteres `new Konto()` erstellt ein eigenes Konto mit eigenem Guthaben.
Die Zahlen im Beispiel sind Cent: `250` bedeutet 2 Euro und 50 Cent.

`private` vor dem Feld bedeutet: Code außerhalb der Klasse `Konto` kann
nicht direkt darauf zugreifen. Stattdessen nutzt er die angebotenen
Methoden. Unsere Einzahlungsmethode akzeptiert nur positive Beträge, die
den Zahlenbereich von `int` nicht überschreiten. Sie meldet mit `true` oder
`false`, ob sie die Einzahlung angenommen hat.

## Konstruktoren und Referenzen

Ein **Konstruktor** hilft beim Erstellen eines Objekts, Anfangswerte zu
setzen. Er trägt den Klassennamen und hat keinen Rückgabetyp. In unserem
Beispiel setzt der Konstruktor `Konto()` den Kontostand auf 0, sobald
`new Konto()` ein Konto erstellt. `this.guthabenCent` meint dabei das Feld
des gerade erzeugten Kontos.

Ein Konstruktor kann auch Werte entgegennehmen, zum Beispiel
`Konto(int startwert)`. So kann jedes neue Objekt unterschiedliche
Anfangswerte erhalten. Ohne selbst geschriebenen Konstruktor stellt Java
einen parameterlosen Standardkonstruktor bereit; ein `int`-Feld beginnt dann
ebenfalls bei 0.

Eine Objektvariable enthält eine **Referenz** auf das Objekt. Wenn du sie
einer zweiten Variablen zuweist, zeigen beide auf dasselbe Objekt; damit
wird nicht automatisch eine unabhängige Kopie erzeugt. `null` bedeutet,
dass eine Referenz gerade auf kein Objekt zeigt. Ein Methodenaufruf auf
`null` führt zu einer `NullPointerException`.

Das vollständige Beispiel gibt für das erste Konto `250`, für das zweite
`100` und für die negative Einzahlung `false` aus.

## Übungen und Selbstkontrolle

1. Lege ein zweites Konto an und zahle 100 Cent ein. Das erste Konto soll
   weiterhin seinen eigenen Stand behalten.
2. Versuche `einzahlen(-10)`. Die Methode liefert `false` und verändert das
   Guthaben nicht.
3. Ergänze eine Methode, die einen positiven Betrag nur dann abhebt, wenn
   genug Guthaben vorhanden ist. Prüfe erfolgreiche und abgelehnte Abhebungen.

**Stolperstelle:** Eine Klasse ist noch kein einzelnes Konto. Erst `new`
erstellt ein Objekt. Methoden ohne `static` benötigen ein passendes Objekt
für den Aufruf.

[Zur Übersicht](../README.md) · [Weiter: Fehlerbehandlung](../09-fehlerbehandlung/README.md)
