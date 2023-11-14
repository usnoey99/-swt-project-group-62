<!-- (c) https://github.com/MontiCore/monticore -->
# SWT - Blatt 4

(c) RWTH Aachen University - Lehrstuhl für Software Engineering

Prof. Bernhard Rumpe<br>
Mathias Pfeiffer, M. Sc.<br>
Hendrik Kausch, M. Sc.<br>
Dipl.-Inform. Deni Raco<br>

> **DEADLINE**: Dienstag, 21.11.2023 um 16:00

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
umlp Verwaltung {
  class Person {
    int age;
  }

  class Paper {
    List<String> lines;
  }

  association [1] Person -> (owns) Paper [*];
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

Die oben genannte Web-Applikation wurde aus der Datei `Verwaltung.umlp`
generiert. Um Änderungen am generierten System vorzunehmen, pushen Sie
Änderungen des Modells auf den Default-Branch Ihres Git-Repositories. Die letzte
erfolgreiche Pipeline veröffentlicht Ihr generiertes System automatisch.

## Aufgabe 4.1 (10 Punkte)

Sie befinden sich im Entwurf eines Campusverwaltungssystems zur Verwaltung von
Personen, Veranstaltungen und Räumen. Dabei machen Sie sich genauere Gedanken
über die Datenstruktur des Systems.

> Das System besteht aus einer Menge an Personen und Veranstaltungen, die es
verwaltet. Jede Person hat einen Namen. Eine Person ist entweder ein Student
oder ein Mitarbeiter. Studenten haben eine Matrikelnummer, Mitarbeiter eine
Kennung. Die vom System verwalteten Veranstaltungen sind Vorlesungen und
Seminare. Es können aber noch andere Arten von Veranstaltungen verwaltet werden.
Jede Veranstaltung hat einen Namen und eine Teilnehmerzahl, die nicht
überschritten werden darf
>
> Des Weiteren verwaltet das System Räume. Ein Raum wird von genau einem System
verwaltet. Jeder Raum hat eine Nummer und eine Anzahl an Plätzen, die er bietet.
Veranstaltungen finden in mindestens einem Raum statt. Eine Veranstaltung wird
von mindestens einem Mitarbeiter betreut. Studenten können beliebig viele
Veranstaltungen besuchen.

Ihr Kollege hat dazu bereits ein grafisches Klassendiagramm erstellt:

> <img src="Verwaltung-Grafisch.png"/>

Ermöglichen Sie die Tool-Unterstützte, generative Weiterverarbeitung dieses
Entwurfs, indem Sie eine textuelle Fassung des Klassdiagrams erstellen. Bennen
Sie das Klassendiagramm `Verwaltung` und legen es in der existierenden Datei
`Verwaltung.umlp` neben diesem Aufgabenblatt ab. Sie dürfen den bereits
vorhandenen Inhalt überschreiben.

**Hinweise**: Nutzen Sie die textuelle Syntax der Klassendiagramme, die Sie in
der Vorlesung kennengelernt haben. Ändern Sie keine Namen oder Typen gegenüber
dem grafischen Modell.

Sie können, wenn Sie Java 11 installiert haben, das beigelegte UMLP-Tool lokal
ausführen. Damit überprüfen Sie, dass ihr Modell korrekt verarbeitbar ist. Dazu
können Sie folgenden Befehl ausführen:

```bash
java -jar UMLPTool.jar -i ./Verwaltung.umlp
```

Eventuelle Warnungen bezüglich der `scan urls` dürfen Sie ignorieren. Sollte Ihr
Modell syntaktische Fehler haben, gibt die Konsole einen Fehler aus.
Beispiel-Modell mit invalider Syntax:

```
umlp Verwaltung {

  klasse Veranstaltungssystem;

}
```

Beispiel-Aufruf des Tools mit Fehlermeldung:

```bash
$ java -jar UMLPTool.jar -i ./Verwaltung.umlp
...
[ERROR] no viable alternative at input 'klasse' ...
```

Bei erfolgreichem Aufruf erhalten Sie generierte Klassen im Ordner `target`.

Wenn Sie Gradle installiert haben, können Sie allternativ die beigelegten
Gradle-Skripte verwenden. Navigieren Sie in das Verzeichnis `scripts`:

```bash
cd scripts
```

Und führen dann den Task `generateJavaCode` aus:

```bash
gradle generateJavaCode
```

Sie können auch lokal einen Webserver mit der generierten Applikation starten. Führen Sie (im Verzeichnis `blatt4/scripts`) den folgenden Gradle-Task aus:

```bash
gradle runServer
```

Der Task wird nicht terminieren, sondern einen Webserver starten. Der Webserver
ist bereit, wenn Sie folgende Ausgabe sehen:

> Started VerwaltungServerApplication

Die lokal gehostete Website ist dann unter folgendem Link verfügbar:

> http://localhost:8081/

Wie bereits aus vergangenen Aufgabenblättern bekannt, dürfen Sie sich zur
Qualitätssicherung Ihrer Abgabe gerne eigene Gitlab CI/CD-Jobs definieren. Der
von uns bereitgestellte Job names `Automatische Bereitstellung` darf allerdings
nicht verändert werden.
