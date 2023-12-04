<!-- (c) https://github.com/MontiCore/monticore -->
# SWT - Lösung 4

RWTH Aachen University - Lehrstuhl für Software Engineering

Prof. Bernhard Rumpe<br>
Mathias Pfeiffer, M. Sc.<br>
Hendrik Kausch, M. Sc.<br>
Dipl.-Inform. Deni Raco<br>

## Einleitung

Wer auch lokal spielen will:
* Java JDK 11+
* Gradle 7+

```bash
$ java --version
openjdk 11.0.13 2021-10-19
$ gradle --version
----------------
Gradle 7.5.1
----------------
```

Probieren geht sofort nach dem Update (Pull) des lokalen Repositories:

```bash
cd blatt4/scripts
gradle runServer
```

Öffnen Sie die (lokale) Website http://127.0.0.1:8081:

<img src="screenshots/initial-website.png"/>

Legen Sie ein `Paper` an, indem Sie `lines` angeben und auf das `+`-Symbol
klicken:

<img src="screenshots/a-value-in.png"/>

Legen Sie jetzt eine `Person` an und verknüpfen Sie die Person mit dem
angelegten `Paper`, indem Sie die `gemId` des Papers in das Feld der Assoziation
`owns` eintragen:

<img src="screenshots/with-assoc.png"/>

## Aufgabe 1 (10 Punkte)

Modellieren Sie die zentrale Klasse des Veranstaltungssystems, indem Sie die
beispielhaften Inhalte aus der beigelegten Datei `Verwaltung.umlp` durch
folgenden Inhalt ersetzen. Das Schlüsselwort `class` wird genutzt um eine Klasse
zu beschreiben, gefolgt von einem Namen und einem Semikolon:

```umlp
/* (c) https://github.com/MontiCore/monticore */
umlp Verwaltung {

  class Veranstaltungssystem;

}
```

Wir werden im Folgenden in das UMLP-Diagramm Klassen und Assoziationen einfügen.
Um die Übersichtlichkeit zu wahren, wiederholen wir nicht den Kontext
`Verwaltung`, sondern gehen davon aus, dass alles unmittelbar unter der Klasse
`Veranstaltungssystem` reingeschrieben werden soll!

> **Hinweis** Überprüfen Sie jederzeit lokal ob ihr Modell verarbeitbar ist,
> indem Sie versuchen Code zu generieren. Sie können dazu die beiligende
> `UMLP.jar` verwenden (`java -jar UMLP.jar`).

Um die Konzepte Student und Mitarbeiter zu modellieren, nutzen Sie erneut das
Schlüsselwort `class`. Statt einem Semikolon geben Sie in geschweiften Klammern
einen Körper (englisch "Body") an, in dem Sie Attribute definieren können.
Verwenden Sie dazu die Syntax-Regel `Typ Name ";"`:

```umlp
  class Student {
    String name;
    int matrikelnummer;
  }

  class Mitarbeiter {
    String name;
    String kennung;
  }
```

Modellieren Sie jetzt die Kompositionen zwischen dem Veranstaltungssystem und
den gerade definierten Klassen, indem Sie das Schlüsselwort `composition`
verwenden. Denken Sie dabei an die Kardinalitäten (`[*]`) auf Seite der
Studenten- bzw. Mitarbeiter-Klasse:

```umlp
  composition Veranstaltungssystem -> Student [*];
  composition Veranstaltungssystem -> Mitarbeiter [*];
```

Um das Konzept eines Raumes zu modellieren, können Sie folgende Klasse anlegen:

```umlp
  class Raum {
    int raumNummer;
    int anzahlPlaetze;
  }
```

Das Veranstaltungssystem verwaltet beliebig viele Räume. Das grafische
Klassendiagramm benutzt eine Rolle um das Ende der Assoziation zu benennen:

```umlp
  association [1] Veranstaltungssystem -> (verwaltet) Raum [*];
```

Schliesslich bleibt noch das Konzept einer Veranstaltung mit einer
enstprechenden Menge von Kompositionen und Assoziationen. Achten Sie auch hier
auf die Rollennamen und Kardinalitäten:

```umlp
  class Veranstaltung {
    String name;
    int teilnehmerzahl;
  }

  composition Veranstaltungssystem -> Veranstaltung [*];
  association [*] Veranstaltung -> Raum [1..*];
  association [1..*] Mitarbeiter -> (betreut) Veranstaltung;
  association [*] Student -> (nimmtTeil) Veranstaltung [*];
```

## Resultat

Warten Sie den Job names `Automatische Bereitstellung` der Gitlab CI/CD Pipeline
ab, und öffnen Sie die gehostete Website:

> https://studentprojects.se-rwth.de/swt2324/89352/
>
> **Der letzte Schrägstrich ist wichtig**

Alternativ können Sie (Java und Gradle vorausgesetzt) lokal ausprobieren:

```bash
cd blatt4/scripts
gradle runServer
```

Öffnen Sie die (lokale) Website:

> http://127.0.0.1:8081

<img src="screenshots/final-website.png"/>

> **Hinweis, Beta**: Damit Ihnen eine grafische Repräsentation des
> Objektdiagrams angezeigt werden kann, müssen Sie ein korrektes Objektdiagramm
> erzeugen. Insbesondere müssen die Assoziationen korrekt angegeben werden.
> Legen Sie deswegen zuerst die Objekte an und verbinden Sie die Assoziationen,
> indem Sie die passenden gemIds in die dazugehörigen Felder eintragen. Ggfs.
> müssen Sie die Website neu laden (F5).

Beispiel:

<img src="screenshots/final-beispiel.png"/>

> **Hinweis**: Geben Sie mehrere Assoziationen durch Kommas getrennt an. In dem
obigen Beispiel würde ein weiterer Student mit ID `5` also in das
Veranstaltungssystem eingetragen, indem man in das Feld `student` der Klasse
`Veranstaltungssystem` einträgt `0,5`. Ggfs. müssen Sie die Website neu laden
(F5), damit der Graph aktualisiert wird.
