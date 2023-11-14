<!-- (c) https://github.com/MontiCore/monticore -->
# SWT - Lösung 2

(c) RWTH Aachen University - Lehrstuhl für Software Engineering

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
cd blatt2
gradle compileJava
```

## Aufgabe 2.1 (3 Punkte)

Legen Sie die Datei `blatt2/.gitlab-ci.yml` mit folgendem Inhalt an:

```yml
Kompilieren mit Gradle:
  image: registry.git.rwth-aachen.de/monticore/container-registry/gradle:7.4.2-jdk11
  script:
    - cd blatt2
    - gradle compileJava    
```

> **Hinweis**: Anders als in Blatt 0 fälschlicherweise behauptet, müssen Sie
> keine weiteren Angaben in Form von `tags` machen. Beachten Sie dazu auch die
> von uns herausgebene Lösung zu Blatt 0 und auch den gleichlautenden Hinweis in
> Aufgabenblatt 02!

## Aufgabe 2.2 (3 Punkte)

Legen Sie die Datei `blatt2/code/MyFirstTest.java` mit folgendem Inhalt an:

```java
/* (c) https://github.com/MontiCore/monticore */
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MyFirstTest {

  /** 
   * Überprüft die korrekte Funktionsweise der Berechnung der transitiven
   * Hülle anhand eines simplen Beispiels.
   */
  @Test
  public void testSimple() {
    /*
     * / 0, 1 \
     * \ 1, 0 /
     */
    ArrayList<List<Boolean>> m = new ArrayList<>();
    m.add(new ArrayList<>(List.of(false, true)));
    m.add(new ArrayList<>(List.of(true, false)));

    var t = new TransitiveClosure();
    var res = t.closure(m);

    assertTrue(res.get(0).get(0), "Kante 0->0 erwartet");
    assertTrue(res.get(1).get(0), "Kante 1->0 erwartet");
    assertTrue(res.get(0).get(1), "Kante 0->1 erwartet");
    assertTrue(res.get(1).get(1), "Kante 1->1 erwartet");
  }

}
```

Den Inhalt der Test-Methode können Sie in grossen Stücken aus der Main-Klasse
kopieren, inkl. Imports. Das `assertTrue` findet man zB. in den JUnit-Docs:

> https://junit.org/junit5/docs/current/user-guide/

Aber eine Google- oder ChatGPT-Anfrage helfen auch. Denken Sie daran, dass die
Methode eine statische Methode ist und deswegen einen `static`-Import braucht.

Wenn Sie probieren möchten den Test lokal auszuführen:

```bash
$ cd blatt2
$ gradle test
> Task :test

MyFirstTest > testSimple() PASSED
```

Oder für nähere Hinweise zu eventuell scheiternden Tests oder
Kompilationsvorgängen:

```bash
gradle test --info
```

## Aufgabe 2.3 (3 Punkte)

Fügen Sie der Datei `blatt2/.gitlab-ci.yml` folgenden Inhalt hinzu:

```yml
Testen mit Gradle:
  image: registry.git.rwth-aachen.de/monticore/container-registry/gradle:7.4.2-jdk11
  script:
    - cd blatt2
    - gradle test    
```

## Aufgabe 2.4 (1 Punkt)

Fügen Sie der Klasse `MyFirstTest` in der Datei `blatt2/code/MyFirstTest.java`
folgende Methode hinzu: 

```java
  /** 
   * Überprüft die korrekte Funktionsweise der Berechnung der transitiven
   * Hülle bei invalidem Input. Es wird erwartet, dass der Output eine leere 
   * Liste ist.
   */
  @Test
  public void testIncorrectInput() {
    /*
     * [ 0, 1 ]
     */
    ArrayList<List<Boolean>> m = new ArrayList<>();
    m.add(new ArrayList<>(List.of(false, true)));

    var t = new TransitiveClosure();
    var res = t.closure(m);

    assertTrue(res.isEmpty(), "Leere Rückgabe erwartet");
  }
```

Wenn Sie probieren möchten die Tests lokal auszuführen:

```bash
$ cd blatt2
$ gradle test
> Task :test

MyFirstTest > testSimple() PASSED

MyFirstTest > testIncorrectInput() PASSED
```

## Zusatz - Überdeckungsreports mit JaCoCo

> **Hinweis**: Die folgende Erklärung ist aktuell eine optionale
> Zusatzinformation und kann dazu genutzt werden eine bessere Übersicht über den
> Zustand Ihrer Tests zu erhalten.

Aufmerksamen Übungsteilnehmern ist vielleicht aufgefallen, dass unsere Tests genau zwei Fälle abdecken:

1. Eine valide Eingabe, die dazu führt, dass im Vergleich zum originalen Graphen
   neue Kanten hinzukommen, also die Zeilen 23-41 ausgeführt werden.
2. Eine invalide Eingabe, die dazu führen, dass die Zeilen 17-22 ausgeführt
   werden.

Insgesamt werden damit alle Zeilen mindestens einmal ausgeführt. Man spricht
hier von Abdeckung aller Code-Statements (engl. "statement coverage"). Sie
werden diesen Begriff zu einem späteren Zeitpunkt in der Vorlesung detaillierter
kennenlernen. Sie können diese "Coverage" sichtbar machen, indem Sie ein
geeignetes Werkzeug nutzen. Wir werden hier JaCoCo, speziell dessen
[Gradle-Plugin][jacoco] verwenden.

Geben Sie in der `build.gradle` unter dem `java`-Plugin das `jacoco`-Plugin an:

```groovy
plugins {
  // Das Java-Plugin liefert Kompilations-Tasks
  id "java"
  // Das JaCoCo-Plugin liefert einen Task zur Erzeugung eines Coverage-Reports
  id "jacoco"
}
```

Führen Sie dann sowohl den `test`-Task, als auch den `jacocoTestReport`-Task
aus:

```bash
gradle test jacocoTestReport
```

Als Resultat erhalten Sie einen Report in Form einer HTML-Datei unter dem
folgenden Pfad:

> blatt2/build/reports/jacoco/test/html/index.html

Sie können beispielsweise mit ihrem Dateibrowser an den angegebenen Pfad
navigieren und die Datei `index.html` mit einem Webbrowser öffnen. Das Resultat
sieht beispielsweise so aus:

<img src="screenshots/jacoco-index.png"/>

Sie können Sich in das `default`-Package durchklicken, in die Klasse
`TransitiveClosure` navigieren und darin die Methode `closure(List)`
auswählen. Das Resultat sieht beispielsweise so aus:

<img src="screenshots/jacoco-coverage.png"/>

Zur Erzeugung des Reports haben wir den Stand vor Bearbeitung der Aufgabe 2.4
gewählt. Ein Test für die invalide Eingabe fehlt also noch. Wir können
beobachten, dass die entsprechenden Zeilen Orange bzw. Rot markiert sind. Orange
bedeutet hier, dass die Zeile zwar ausgeführt wurde, aber eins der möglichen
Resultate, nämlich `true`, nicht erreicht wurde. Rot bedeutet die Zeile wurde
nie erreicht.

Durch Implementierung eines weiteren Tests wie in Aufgabe 2.4 verlangt und erneutem Ausführen der Tasks:

```bash
gradle test jacocoTestReport
```

...ergibt sich ein neues Bild:

<img src="screenshots/jacoco-coverage2.png"/>

[jacoco]: https://docs.gradle.org/current/userguide/jacoco_plugin.html