<!-- (c) https://github.com/MontiCore/monticore -->
# Softwaretechnik - Blatt 7

(c) RWTH Aachen University - Lehrstuhl für Software Engineering

Prof. Bernhard Rumpe<br>
Mathias Pfeiffer, M. Sc.<br>
Hendrik Kausch, M. Sc.<br>
Dipl.-Inform. Deni Raco<br>

> **DEADLINE**: Dienstag, 19.12.2023 um 16:00

## Aufgabe 7.1 (5 Punkte)

In einem Java Projekt zur Entwicklung von Software für theoretische Probleme 
wird Maven als Build Tool genutzt. Die Entwicklungsartefakte werden über 
ein Maven Repository verwaltet. Ihnen ist eine Maven `pom.xml` gegeben.
Sie können den mitgelieferten Unit-Test `test/GcdTest.java` ausführen. Starten
Sie in einer Konsole den Befehl `mvn test`, vorrausgesetzt Sie haben Maven 3.8+
und JDK 11 installiert. Alternativ können Sie einen CI/CD-Job mit dem Image
`registry.git.rwth-aachen.de/monticore/container-registry/maven:3-jdk-11`
nutzen.

```yaml
Test mit Maven:
  image: registry.git.rwth-aachen.de/monticore/container-registry/maven:3-jdk-11
  script:
    - cd blatt7
    - mvn test 
```

Erstellen Sie eine äquivalente `build.gradle` Datei:

```groovy
plugins {
  id 'java'
  id 'jacoco'
}

group = 'de.beispiel'
version = '1.0-SNAPSHOT'
description = 'theoretische-probleme'
java.sourceCompatibility = JavaVersion.VERSION_11

sourceSets.main.java.srcDirs = ["code"]
sourceSets.test.java.srcDirs = ["test"]

repositories {
  maven {
    url = uri("https://nexus.se.rwth-aachen.de/content/groups/public")
  }
}

ext {
  // Für alle Variablen/Properties
  guavaVersion = '32.1.2-jre'
  junitVersion = '5.10.0'
}

dependencies {
  implementation "com.google.guava:guava:$guavaVersion"
  testImplementation(platform('org.junit:junit-bom:5.10.0'))
  testImplementation('org.junit.jupiter:junit-jupiter')
}

test {
  useJUnitPlatform()
}
```

Zur Überprüfung können Sie den Gradle-`test`-Task verwenden.

```yaml
Test mit Gradle:
  image: registry.git.rwth-aachen.de/monticore/container-registry/gradle:7.4.2-jdk11
  script:
    - cd blatt7
    - gradle test
```

## Aufgabe 7.2 (8 Punkte)

Erweitern Sie die Unittests, sodass Anweisungs- und Zweigüberdeckung aller
Klassen in `code/` erreicht wird:

* [GcdTests.java](test/GcdTests.java)
* [KnapsackTests.java](test/KnapsackTests.java)
* [TransitiveClosure.java](test/TransitiveClosureTests.java)

> **Hinweis**: Da die Aufgabestellung, spezifisch die erste Version der Klasse
> `TransitiveClosure.java`, falsch implementiert war, haben wir uns entschieden
> Ihnen für diesen Teilaspekt (Coverage der Klasse `TransitiveClosure.java` zu
> erreichen) automatisch die volle Punktzahl zu geben. Wir bitten die
> Unannehmlichkeiten zu entschuldigen. In der hier verwendeten
> [`TransitiveClosure.java`](code/TransitiveClosure.java) haben wir die
> Implementation der transitiven Hülle gefixt. Danke für die hilfreichen
> Hinweise aus der Globalübung!

## Aufgabe 7.3 (3 Punkte)

Erweitern Sie das Gradle-Skript aus Aufgabe 1 um das [JaCoCo-Plugin][jacoco].
Legen Sie neben dieses Übungsblatt eine Datei `.gitlab-ci.yml`. Definieren Sie
dort einen Job names `Coverage Report`, der die Tests ausführt und einen
JaCoCo-Report erstellt. Hängen Sie die von JaCoCo generierten Dateien (`build/reports/jacoco`) als Artefakt an den Job an:

```yaml
Coverage Report:
  image: registry.git.rwth-aachen.de/monticore/container-registry/gradle:7.4.2-jdk11
  script:
    - cd blatt7
    - gradle test jacocoTestReport
  artifacts:
    paths:
      - blatt7/build/reports/jacoco/test/html
```

Sie können sich bei korrekter Umsetzung den Report online ansehen. Klicken Sie
auf in der Job-Übersicht den Job `Coverage Report` an, wählen Sie dann "Browse"
am rechten Rand um die Job-Artefakte anzusehen. Navigieren Sie durch die
Ordnerstruktur und klicken Sie auf `index.html`. Navigieren Sie in das
`default`-Paket um Details der einzelnen Tests zu sehen:

<img src="screenshots/coverage-overview.png"/>

Weiteres Durchklicken gibt Zeilenweise Aufschlüsselung der Abdeckung. In
folgendem Beispiel wurde vergessen den Fall `bound <= 0` zu testen (Tests für
`weights.size() != value.size()` und `weights.size() == value.size()`
existieren):

<img src="screenshots/coverage-code.png"/>

[swtools]: https://moodle.rwth-aachen.de/course/view.php?id=24730
[jacoco]: https://docs.gradle.org/current/userguide/jacoco_plugin.html
