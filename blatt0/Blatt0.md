<!-- (c) https://github.com/MontiCore/monticore -->
# SWT - Blatt 0

(c) RWTH Aachen University - Lehrstuhl für Software Engineering

Prof. Bernhard Rumpe<br>
Mathias Pfeiffer, M. Sc.<br>
Hendrik Kausch, M. Sc.<br>
Dipl.-Inform. Deni Raco<br>

## Aufgabe 0.1

> **DEADLINE**: Donnerstag, 19.10.2023 um 08:00

Loggen Sie sich auf der Gitlab-Instanz der RWTH Aachen ein. Sie können dazu das
Single Sign-On der RWTH verwenden: https://git.rwth-aachen.de/

Finden Sie die Kennung ihres Gitlab Account heraus. Navigieren Sie dazu auf ihr
Profilbild am oberen rechten Rand und Notieren sich die Zeichenfolge unter Ihrem
Anzeigenamen. Die Kennung beginnt mit einem `@`. 

> **Beispiel**: Meine Kennung lautet "mathias-pfeiffer":
> 
> <img src="screenshots/gitlab-kennung.png" width=50%/>


1. Nehmen Sie an der Umfrage zur Kennungsmitteilung für Elektronische Abgaben
auf Moodle teil. Sie benötigen dazu ihre Gitlab-Kennung.
1. Melden Sie sich dann ebenfalls in Moodle in der Gruppenverwaltung
"Übungsgruppen" für eine Gruppe an.

Nach Ablauf der ersten Deadline wird Ihnen ein Gitlab-Projekt zugeteilt, in dem
Sie die folgenden Aufgaben bearbeiten können.

## Vorraussetzung für die weiteren Aufgaben

1. Konsole verfügbar (Bash, Tcsh, Powershell, Cygwin o.Ä.)
1. Git installiert & auf dem Pfad (`$PATH`)

Testen Sie Ihre Installation, indem Sie folgende Kommandos in die Konsole Ihrer
Wahl eingeben und die Versionsnummern prüfen:

```bash
git --version
```

Beispiel-Output:

```bash
$ git --version
git version 2.30.0
```

## Aufgabe 0.2 (3 Punkte)

> **DEADLINE**: Dienstag, 24.10.2023 um 16:00

Nachdem die Gruppenzuweisung erfolgt ist, hat das System für Sie ein
Gitlab-Projekt angelegt. Sie finden Ihre Projekt auf der
[RWTH-Gitlab-Instanz][gitlab] in folgender Gruppe:

> [se-student/ws2324/lectures/swt/][swt]

In Ihrem Projekt finden Sie dieses Übungsblatt in Markdown-Form. Legen Sie
neben diesem Übungsblatt eine Datei "Team.md" an. Jedes Teammitglied notiert
dort seinen Namen, commited und pusht seine Änderungen. Die Punkte werden nur
vergeben, wenn jedes Teammitglied selbst seinen Namen eingetragen hat.

> **Hinweis:** Wir evaluieren dazu ausnahmsweise und nur in dieser Aufgabe die
Fähigkeit etwas zu committen. In allen anderen Aufgaben zählt nur das Ergebnis.

> **Hinweis:** Die Installation und der Umgang mit Git wird ausführlich in
> unserem Selbstlernbaustein ["Werkzeuge für die Softwareentwicklung"][swtools]
> beschrieben. Ausserdem finden Sie auf der Seite
> https://se-rwth.github.io/swt_material/ Klausurrelevantes Material, u.A. zum
> Thema "Werkzeuge".

## Aufgabe 0.3 (3 Punkte)

> **DEADLINE**: Dienstag, 24.10.2023 um 16:00

Zur Qualitätssicherung ihrer Abgaben können Sie sich durch Gitlab's
Automatisierung unterstützen lassen. Gitlab organisiert seine Automatisierung,
genannt CI/CD (Continuous Integration & Continuous Deployment), in Pipelines,
Stages und Jobs. Dabei besteht eine Pipeline aus Stages (Abschnitten), die es
erlauben Abhängigkeiten darzustellen und die Pipeline zu strukturieren. Wir
werden den Aspekt der Stages erstmal vernachlässigen, da wir nur sehr einfache
Pipelines benötigen. Eine Stage besteht wiederum aus Jobs. Jobs beinhalten die
Befehle, die bei jedem Commit ausgeführt werden.

Sie haben als Teil dieser Aufgabe eine Datei `.gitlab-ci.yml` im
Stammverzeichnis der SWT-Aufgaben erhalten. Diese YAML-Datei spezifiziert die
Aufgaben, die automatisiert bei jedem Commit ausgeführt werden sollen. Die Datei
beinhaltet folgenden Block:

```yml
Blatt 0:
  trigger:
    include: blatt0/.gitlab-ci.yml
  rules:
    - changes:
        - blatt0/**/*
```

Dieser Block definiert einen Job namens `Blatt 0`. Dieser Job `trigger`'t die
Auswertung einer weiteren YAML-Datei `blatt0/.gitlab-ci.yml`, die Sie im
Folgenden anlegen werden. Weiterhin ist eine Regel angegeben, die beschreibt
wann der Job `Blatt 0` ausgeführt wird: Jede Änderung an Dateien die unter
`blatt0` liegen (siehe `changes`) sorgen für die Ausführung des Jobs. Die Sterne
sind *Wildcards* für Dateien (`*`) und Pfad (`**`).

Sie finden eine Übersicht der Pipelines unter dem Reiter "CI/CD" in Ihrem
Gitlab-Projekt. Der Direktlink dorthin lautet:

> https://git.rwth-aachen.de/se-student/ws2324/lectures/swt/project-group-62/-/pipelines

Dort sehen Sie, dass die letzte Pipeline gescheitert ist. Beispielbild:

<img src="screenshots/ci-vorher.png"/>

Der Status ist `failed` (gescheitert). Der Commit `Vorher` war der Auslöser der
Pipeline. Unter `Stages` wird die Struktur der Pipeline dargestellt. Durch Click
auf die erste Stage (das rote X links vom Pfeil) öffnet sich ein Dropdown mit
allen Jobs der Stage, hier `Blatt 0`. Der Job ist gescheitert, Hovern über dem
Job verrät den Grund. Die im Job `Blatt 0` angegebene Datei
`blatt0/.gitlab-ci.yaml` existiert nicht!

Legen Sie die YAML-Datei `blatt0/.gitlab-ci.yml` an. Denken Sie daran die Datei
einzuchecken. zB:
* `git add blatt0/.gitlab-ci.yml` und
* `git commit -m '.gitlab-ci.yml hinzugefügt'`, 
* `git push`.

Die Pipeline scheitert weiterhin, allerdings mit einem neuen Grund: Die
angelegte Datei beinhaltet keine Jobs. Gitlab meldet invalide Syntax:

<img src="screenshots/ci-datei-hinzugefuegt.png"/>

Zur Ausführung der Pipeline benötigt man einen Rechner. Diesen nennt Gitlab
"Runner". Ein Projekt kann mehrere Runner besitzen. Ein Runner ist nichts weiter
als die ein Netzwerkfähiger Rechner, auf dem die nötige von Gitlab
bereitgestellte Software läuft. Der Runner wird über Commits benachrichtigt und
arbeitet dann das Skript ab. Der Lehrstuhl für Software Engineering stellt
Runner für die Studentischen Projekte zur Verfügung. Sie müssen hier nichts
weiter tun.

Da verschiedene Jobs verschiedene Anforderungen an die installierte Software
(zB. Docker) oder Umgebung (Unix oder Windows) haben können, sieht Gitlab
mehrere Lösungen vor. Ein Runner kann angeben, welche Umgebung er bereitstellt.
Dazu wird der Runner "getaggt". Je nach Konfiguration wird dieser Runner dann
nur zur Bearbeitung eines Jobs herangezogen, wenn der Job nach eben jenem Tag
verlangt. Desweiteren können Runner die Bearbeitung der Jobs in einem
Docker-Container erledigen. Der passende Container lässt sich dann durch die
Job-Definition angeben.

Folgendes Beispiel definiert einen Job `Hello World`. Die `tags` verlangen nach
einem Runner, der angibt `docker` zu können. Am Lehrstuhl für Software
Engineering ist es Konvention, dass so getaggte Runner diejenigen sind, die die
Ausführung des Jobs in einen Docker-Container verlegen. Durch die Angabe des
`image` wird gesteuert welcher Docker-Container gestartet wird. In dem Beispiel
wird Ubuntu verwendet. Der Runner bezieht das `image` per Default von
[Docker-Hub][hub]. Mit dem `script`-Block werden durch Zeilen getrennt Konsolen-Befehle angegeben, die ausgeführt werden sollen. Das Beispiel benutzt den `echo` Konsolenbefehl um den String `Hello World!` auszugeben:

```yaml
Hello World:
  tags:
    - docker
  image: ubuntu
  script:
    - echo "Hello World!"
```

> **Vorsicht:** Verwenden Sie für die bewerteten SWT-Aufgaben bitte keine Images
> von [Docker-Hub][hub]. Für nicht-lizensierte Benutzer besteht ein Limit von
> 100 Downloads pro 6 Stunden. Da aus Kostengründen alle SWT-Gruppen auf die
> selben Runner zurückgreifen, ist dieses Limit schnell aufgebraucht und weitere
> Pipelines scheitern einige Zeit lang.

Definieren Sie in der von Ihnen angelegten `.gitlab-ci.yml`-Datei einen eigenen
Job names "`Hello World`", der die Namen Ihrer Teammitglieder ausgibt. Geben sie
dem Job den Tag `docker`, damit der richtige Runner zur Ausführung benutzt wird.
Benutzen Sie folgendes Image für den Job:
`registry.git.rwth-aachen.de/monticore/container-registry/gradle:7.4.2-jdk11`.

Prüfen Sie die korrekte Ausführung Ihres Jobs, indem Sie zur Übersicht der
Pipelines navigieren und sicherstellen, dass alle Jobs erfolgreich waren (Trigger-Job `Blatt 1` sowie der resultierende `Hello World`-Job):

<img src="screenshots/ci-jobs-erfolgreich.png"/>

Vergewissern Sie sich, dass die Ausgabe des Jobs Ihre Namen beinhaltet. Klicken Sie sich dazu zur Ausgabe des `Hello World`-Jobs durch. Beispielbild:

<img src="screenshots/ci-job-ausgabe.png"/>

[gitlab]: https://git.rwth-aachen.de
[swt]: https://git.rwth-aachen.de/se-student/ws2324/lectures/swt/
[swtools]: https://moodle.rwth-aachen.de/course/view.php?id=24730
