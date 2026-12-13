# 03: Ein- und Ausgabe

## Das lernst du

Du gibst Texte aus und liest Eingaben über das Terminal oder das
Ausgabefenster deiner IDE ein. Das vollständige Beispiel:
[Begruessung.java](Begruessung.java).

## Ausgabe

`System.out.println("Hallo");` gibt Text aus und beginnt danach eine neue
Zeile. `System.out.print("Hallo");` bleibt dagegen in derselben Zeile. So
kann eine Frage direkt vor der Eingabe stehen. Mit `+` kannst du Text und
Variablen verbinden.

## Eingabe Schritt für Schritt

1. `import java.util.Scanner;` macht die Klasse `Scanner` verfügbar.
2. `new Scanner(System.in)` verbindet den Scanner mit der Standardeingabe.
3. `scanner.nextLine()` wartet auf eine Zeile und liefert sie als `String`
   zurück. Mit Enter schickst du sie ab. )
4. `Integer.parseInt(text)` versucht, einen Text wie `"25"` in einen `int`
   umzuwandeln. Ohne die Umwandlung bleibt die Eingabe Text.
5. `scanner.close()` schließt den Scanner, sobald er nicht mehr benötigt wird.
   Das gibt die Ressourcen (hier: die Verbindung zu `System.in`) wieder frei.
   Ohne `close()` bleiben Ressourcen belegt – das kann zu Speicherlecks führen.

Führe das Beispiel aus und gib nacheinander `Mira` und `25` ein. Die
Ausgabe enthält dann:

```text
Hallo Mira!
Naechstes Jahr bist du 26.
```

Fragen und Eingaben stehen je nach Terminal oder IDE in denselben Zeilen.
Das Beispiel erwartet eine ganze Zahl, die sich beim Addieren von 1 noch als
`int` darstellen lässt. Bei `abc`, einer leeren Zeile oder einer zu großen
Zahl kann Java den Text nicht als `int` lesen und meldet einen Fehler. Wie
ein Programm darauf reagieren kann, zeigt
[Einheit 09](../09-fehlerbehandlung/README.md).

## Übungen und Selbstkontrolle

1. Frage zusätzlich nach einem Wohnort und gib ihn in einem Satz aus.
2. Lies eine ganze Zahl ein und gib das Doppelte aus. Bei `4` erwartest du
   `8`.
3. Probiere `print` und `println` aus: Wo erscheint die nächste Ausgabe?

**Stolperstellen:** `nextLine()` liest eine ganze Zeile. Mischst du es mit
`nextInt()`, kann ein noch vorhandener Zeilenumbruch zu einer unerwartet
leeren Eingabe führen. In diesem Kurs lesen wir deshalb hier ganze Zeilen.
Das Beispiel schließt `System.in` nicht, damit die Standardeingabe nicht
versehentlich für weiteren Code geschlossen wird.

[Zur Übersicht](../README.md) · [Weiter: Bedingungen](../04-bedingungen/README.md)
