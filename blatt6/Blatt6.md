<!-- (c) https://github.com/MontiCore/monticore -->
# SWT - Blatt 6

(c) RWTH Aachen University - Lehrstuhl für Software Engineering

Prof. Bernhard Rumpe<br>
Mathias Pfeiffer, M. Sc.<br>
Hendrik Kausch, M. Sc.<br>
Dipl.-Inform. Deni Raco<br>

> **DEADLINE**: Dienstag, 12.12.2023 um 16:00

## Vorraussetzung

1. Konsole verfügbar (Bash, Tcsh, Powershell, Cygwin o.Ä.)
2. Git installiert & auf dem Pfad (`$PATH`)

Testen Sie Ihre Installation, indem Sie `git --version` in die Konsole Ihrer
Wahl eingeben. Beispiel-Output:

```bash
$ git --version
git version 2.30.0
```

## UMLP-Tool

Die UMLP ist eine Teilmenge der Modellierungssprache *UML* mit dem Fokus auf die
Programmieranwendung (z.B. für Softwaresysteme, das *P* steht für _für
Programmierung geeignet_). Ein Beispiel für die Anwendung ist das UMLP-Tool,
welches dafür benutzt wird, datenzentrierte Anwendungen von Klassendiagrammen
und OCL zu erzeugen. Ein Beispiel-UMLP-Modell sieht zB. so aus:

```
classdiagram Library {

  class Staff {
    String name;
  }

  class RowOfBooks {
    int number;
  }

  association reponsibleFor [1..*] Staff -> RowOfBooks [*];

}
```

In dieser Aufgabe werden Sie das UMLP-Tool benutzen. Das Tool kann aus
UMLP-Modellen lauffähige Applikationen generieren. Konkret haben wir das Tool so
eingerichtet, dass eine interaktive Website generiert wird. Wir stellen diese
Website für Sie unter folgender URL bereit:

> https://studentprojects.se-rwth.de/swt2324/89352/
>
> **Der letzte Schrägstrich ist wichtig**

Die Zugangsdaten lauten:

> Name: `umlp`<br>
> Passwort: `UECM3PG78TgTjLxsSCcE` 

Geben Sie diese Zugangsdaten nicht an Dritte. Bitte bedenken Sie, dass die
Website u.A. durch Gitlab CI/CD Pipelines und unsere Server bereitgestellt
werden muss. Es kann deswegen zu leichten Verzögerungen bis zum Sichtbarwerden
geben.

> **Hinweis:** Eigenverantwortung ist in agilen Entwicklungsprozessen wichtig:
Konventionen ersetzen Verbote und Einschränkungen. Deshalb ändern Sie bitte
nichts an den Dateien im ["scripts"-Ordner](scripts)-Ordner, ansonsten kann es
dazu führen, dass Ihre Abgabe nicht korrekt bereitgestellt und bewertet werden
kann.

Die oben genannte Web-Applikation wurde aus der Datei `Library.umlp`
generiert. Um Änderungen am generierten System vorzunehmen, pushen Sie
Änderungen des Modells auf den Default-Branch Ihres Git-Repositories. Die letzte
erfolgreiche Pipeline veröffentlicht Ihr generiertes System automatisch.

Wer lokal ausprobieren möchte:

1. Gradle 7.5 oder 7.6 installiert & auf dem Pfad (`$PATH`)
2. JDK 11

Wechseln Sie zunächst in den Unterordner `scripts`:

```bash
cd scripts
```

Starten Sie dann den Server mittels Gradle:

```bash
gradle runServer
```

Nachdem die Konsole die Meldung `Started LibraryServerApplication` lesen, können
Sie unter folgender URL die lokal gehostete Website sehen:

> http://localhost:8081

## Aufgabe 6.1 (4 Punkte)

Erweitern Sie das bereitgestellte UMLP-Modell ``Library`` in
[`Library.umlp`](Library.umlp). Dieses Modell soll besitzen:

* Eine Klasse `Book`
* Eine Klasse `Person`, welche die Attribute `age` (Typ: `int`) sowie zwei
  Attribute `firstname` und `lastname` (Typ: `String`) hat
* Eine Klasse `Address` mit einem Attribut `street` (Typ: `String`)
* Eine Assoziation `borrows` zwischen `Person` und `Book`, welche jeder Person
  erlaubt, eine beliebige Anzahl von Büchern auszuleihen

## Aufgabe 6.2 (2 Punkte)

Für die Büchereiverwaltung werden zusätzliche Informationen über die Bücher und
die Personen, die diese ausleihen, benötigt. Ergänzen Sie dazu die Klasse `Book`
wie folgt:

* Ein Attribut `title` (Typ: `String`)
* Ein Attribut `borrowDate` (Typ: `java.time.LocalDate`)

Fügen Sie weiter eine Assoziation `mainResidence` zwischen `Person`
und `Address` hinzu, welche jeder Person genau eine Adresse zuweist.

> **Hinweis:** `LocalDate` wird textuell mithilfe des Templates yyyy-MM-dd
> formatiert. Heiligabend diesen Jahres sieht zB. so aus: `2023-12-24`. Daten
> müssen auch so in das laufende System eingegeben werden. Weitere Infos gibts
> in der [Dokumentation][date].

## Aufgabe 6.3 (1 Punkt)

In der UMLP gibt es verschiedene sogenannte Modifier, die die Zugriffsrechte auf
die Attribute oder Methoden angibt. Ein Auszug dieser ist in der Tabelle gegeben
und können, durch das auf der rechten Seite angegebene Zeichen
abgekürzt werden.

| Modifier  | Zeichen |
|-----------|---------|
| public    | +       |
| private   | -       |
| protected | #       |
| derived   | /       |
| readonly  | ?       |

Ergänzen Sie in Ihrem Modell:

* ein Attribut `fullname` (Typ: `String`) mit dem Modifier _derived_ in der
  Klasse `Person`
* ein Attribut `dueDate` (Typ: `java.time.LocalDate`) mit dem Modifier
  _derived_ in der Klasse `Book`

## Aufgabe 6.4 (2 Punkte)

Ein Attribut mit dem Modifier _derived_ ist nicht *persistent* in der Datenbank,
wird somit nicht gespeichert, sondern je nach Kontext berechnet. Der generierte
Code kann mithilfe des TOP-Mechanismus, der Gegenstand der Vorlesung _Software
Language Engineering_ ist, durch handgeschriebenen Code erweitert werden. Ein
Skelett der Erweiterungsmöglichkeit sieht wie folgt aus:

```java
package library;

public class Book extends BookTOP {
  public java.time.LocalDate getDueDate() {
    // Implementieren Sie hier die Logik.
  }
}
```

Implementieren Sie nun die beiden in der vorherigen Aufgabe erstellten Attribute
`dueDate` und `fullname`, indem Sie mit dem TOP-Mechanismus die Klassen `Book`
und `Person` erweitern. Orientieren Sie sich dabei an folgenden Anforderungen:

* Der `fullname` besteht aus den `firstname` und dem `lastname` durch ein
  Leerzeichen getrennt
* Die Ausleihzeit eines Buches in der Bücherei beträgt 3 Monate ab Ausleihpunkt
  (`borrowDate`)

Wir haben zu diesem Zweck bereits Skelette für Sie im [dem dafür vorgesehenen
Ordner](code/library) angelegt:

```
blatt6
├── ...
└── code
    └── library
        ├── Book.java
        └── Person.java
```

> **Hinweis 1:** Verändern Sie nicht die Struktur der zur Verfügung gestellten
> Skelette. Verschieben Sie keine Dateien, verändern Sie nicht die Paketstruktur
> oder -deklaration. Ansonsten kann es dazu führen, dass Ihre Abgabe nicht
korrekt bereitgestellt und bewertet werden kann.

> **Hinweis 2:** Schauen Sie sich die [Dokumentation von LocalDate][date] an, um
> die korrekte Berechnung von `dueDate` zu implementieren. Ausserdem finden Sie
> die generierten Java-Dateien unter `scripts/build/umlp-backend`. Dort können
> Sie u.A. nachsehen, wie sie auf `firstname` und `lastname` zugreifen können.

[date]: https://docs.oracle.com/javase/8/docs/api/java/time/LocalDate.html
