<!-- (c) https://github.com/MontiCore/monticore -->
# Softwaretechnik - Blatt 7

(c) RWTH Aachen University - Lehrstuhl für Software Engineering

Prof. Bernhard Rumpe<br>
Mathias Pfeiffer, M. Sc.<br>
Hendrik Kausch, M. Sc.<br>
Dipl.-Inform. Deni Raco<br>

> **DEADLINE**: Dienstag, 19.12.2023 um 16:00

## Vorraussetzungen

1. Konsole verfügbar (Bash, Tcsh, Powershell, Cygwin o.Ä.)
2. Git installiert & auf dem Pfad (`$PATH`)

Testen Sie Ihre Installation, indem Sie `git --version` in die Konsole Ihrer
Wahl eingeben. Beispiel-Output:

```bash
$ git --version
git version 2.30.0
```

Wer lokal ausprobieren möchte:

1. Maven 3.8+ installiert & auf dem Pfad (`$PATH`)
1. Gradle 7.5 oder 7.6 installiert & auf dem Pfad (`$PATH`)
1. JDK 11

## Aufgabe 7.1 (5 Punkte)

In einem Java Projekt zur Entwicklung von Software für theoretische Probleme 
wird Maven als Build Tool genutzt. Die Entwicklungsartefakte werden über 
ein Maven Repository verwaltet. Ihnen ist folgende Maven `pom.xml` gegeben:

```xml
<?xml version="1.0" encoding="UTF-8" ?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
  <modelVersion>4.0.0</modelVersion>

  <groupId>de.beispiel</groupId>
  <artifactId>theoretische-probleme</artifactId>
  <version>1.0-SNAPSHOT</version>

  <properties>
    <maven.compiler.source>11</maven.compiler.source>
    <maven.compiler.target>11</maven.compiler.target>
    <guavaVersion>32.1.2-jre</guavaVersion>
    <junitVersion>5.10.0</junitVersion>
  </properties>

  <dependencies>
    <dependency>
      <groupId>com.google.guava</groupId>
      <artifactId>guava</artifactId>
      <version>${guavaVersion}</version>
      <scope>compile</scope>
    </dependency>

    <dependency>
      <groupId>org.junit.jupiter</groupId>
      <artifactId>junit-jupiter</artifactId>
      <version>${junitVersion}</version>
      <scope>test</scope>
    </dependency>
  </dependencies>

  <build>
    <sourceDirectory>code</sourceDirectory>
    <testSourceDirectory>test</testSourceDirectory>
  </build>

</project>
```

Sie können den mitgelieferten Unit-Test `test/GcdTest.java` ausführen. Starten
Sie in einer Konsole den Befehl `mvn test`, vorrausgesetzt Sie haben Maven 3.8+
und JDK 11 installiert. Alternativ können Sie einen CI/CD-Job mit dem Image
`registry.git.rwth-aachen.de/monticore/container-registry/maven:3-jdk-11`
nutzen.

Erstellen Sie eine äquivalente `build.gradle` Datei und beachten Sie dabei
folgende Struktur:

```groovy
plugins {
  // ...
}

ext {
  // Für alle Variablen/Properties
  // ...
}

dependencies {
  // ...
}

group = // ...
version = // ...
        
java.sourceCompatibility = ...
```

Zur Überprüfung können Sie den Gradle-`test`-Task verwenden. Nur wenn der 
Task erfolgreich ausgeführt werden kann und dabei der mitgelieferte Test 
läuft, kann diese Aufgabe bewertet werden!

> **Hinweis**: Legen Sie die `build.gradle` Datei neben der `pom.xml` im
> Git-Repository ab. Verwenden Sie insbesondere keine Unterordner. Sichern Sie
> sich mit einem CI/CD-Job ab. Passende Images haben Sie bereits in früheren
> Übungsblättern kennen gelernt.

## Aufgabe 7.2 (8 Punkte)

Erweitern Sie die Unittests, sodass Anweisungs- und Zweigüberdeckung aller
Klassen in `code/` erreicht wird. Verwenden Sie pro `code/`-Klasse eine Test-Klasse.

> **Hinweis**: Legen Sie die Testklassen unter `test/` ab. Bedenken Sie, dass
> die Tests sowohl mit ihrem Gradle-, als auch dem mitgelieferten Maven-Skript
> ausführbar sein müssen.

## Aufgabe 7.3 (3 Punkte)

Erweitern Sie das Gradle-Skript aus Aufgabe 1 um das [JaCoCo-Plugin][jacoco].
Legen Sie neben dieses Übungsblatt eine Datei `.gitlab-ci.yml`. Definieren Sie
dort einen Job names `Coverage Report`, der die Tests ausführt und einen
JaCoCo-Report erstellt. Benutzen Sie das Image
`registry.git.rwth-aachen.de/monticore/container-registry/gradle:7.4.2-jdk11`.
Hängen Sie die von JaCoCo generierten Dateien (`build/reports/jacoco`) als
Artefakt an den Job an.

> **Hinweis**: Nutzen Sie den Selbstlernbaustein [Werkzeuge für die
> Softwareentwicklung][swtools].

Sie können sich bei korrekter Umsetzung den Report bequem online ansehen.
Navigieren Sie zur letztem Ausführung der Pipeline, zB. indem Sie in der
Gitlab-UI auf den Reiter "CI/CD" klicken. Klicken Sie sich zum `Coverage Report`
durch.

Dort angekommen, klicken Sie auf "Browse" um die Job-Artefakte anzusehen.

<img src="screenshots/ci-artefacts.png"/>

Navigieren Sie durch die Ordnerstruktur und klicken Sie auf `index.html`. 

<img src="screenshots/ci-artefacts2.png"/>

Bestätigen Sie die Weiterleitung auf Gitlab Pages durch Klick auf den Link.

> **Hinweis:** Bedenken Sie, dass Gitlab CI-Skripte immer vom Stammverzeichnis
> des Projekts ausgehen. Das gilt sowohl für das Job-Skript, als auch die
> Artefakte!

[swtools]: https://moodle.rwth-aachen.de/course/view.php?id=24730
[jacoco]: https://docs.gradle.org/current/userguide/jacoco_plugin.html
