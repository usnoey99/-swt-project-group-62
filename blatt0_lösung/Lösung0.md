<!-- (c) https://github.com/MontiCore/monticore -->
# SWT - Lösung 0

(c) RWTH Aachen University - Lehrstuhl für Software Engineering

Prof. Bernhard Rumpe<br>
Mathias Pfeiffer, M. Sc.<br>
Hendrik Kausch, M. Sc.<br>
Dipl.-Inform. Deni Raco<br>

## Aufgabe 0.2 (3 Punkte)

### Schritt 1 - Erstellen Sie ein Access Token

Bei der ersten Benutzung werden Sie nach Nutzername und Passwort gefragt. Geben
Sie als Benutzernamen Ihre Gitlab-Handle (ohne das `@`) ein. Als Passwort
empfehlen wir die Verwendung von sogenannten Access Tokens.

Legen Sie ein Access Token wie folgt an. Navigieren Sie auf
`https://git.rwth-aachen.de` zu den Einstellungen (Klick auf Ihr Profilbild,
"Einstellungen" oder "Preferences"):

<img src="screenshots/gitlab-preferences.png"/>

Wählen Sie auf der folgenden Seite am linken Rand den Reiter "Access Token":

<img src="screenshots/gitlab-accesstoken.png"/>

Geben Sie dem Token einen aussagekräftigen Namen, beispielsweise die Verwendung
und/oder den Namen des Rechners, auf dem Sie das Token verwenden möchten. Setzen
Sie ein geeignetes Ablaufdatum, beispielsweise das Semsterende. Stellen Sie
sicher, dass das Token berechtigt ist das Git-Repository zu lesen und zu
schreiben (`read_repository` und `write_repository`):

<img src="screenshots/gitlab-tokenmaske.png"/>

Klicken Sie "Create" und kopieren im folgenden Schirm das Token:

<img src="screenshots/gitlab-newtoken.png"/>

### Schritt 2 - Clonen Sie das Repository

Geben Sie folgenden Befehl in die Konsole ein:

```bash
git clone https://git.rwth-aachen.de/se-student/ws2324/lectures/swt/project-group-62.git
```

Bei der ersten Benutzung werden Sie um Benutzername und Passwort gebeten. Geben
Sie als Benutzernamen Ihre Gitlab-Handle (ohne das `@`) ein. Als Passwort
verwenden Sie das Access Token aus Schritt 1.

### Schritt 3 - Legen Sie `Team.md` an


In Ihrem Projekt finden Sie im Unterverzeichnis `blatt0` dieses Übungsblatt in
Markdown-Form. Legen Sie neben dieses Übungsblatt eine Datei "Team.md" an. Sie
können die Datei auf eine beliebige Art anlegen.

Wechseln Sie mit der Konsole in das lokale Git-Verzeichnis:

```bash
cd project-group-62
```

Fügen Sie die Datei dem Git-Repository hinzu und laden Sie auf den Remote hoch:

```bash
git add blatt0/Team.md
git commit -m "Team.md hinzugefügt"
git push
```

### Schritt 4 - Fügen Sie Ihren Namen hinzu

Jedes Teammitglied stellt sicher den aktuellsten Stand des Repositorys zu
besitzen:

```bash
git pull
```

Jedes Teammitglied fügt in `Team.md` seinen Namen ein. Danach lädt es diese
Änderungen auf den Remote hoch:

```bash
git add blatt0/Team.md
git commit -m "Max Mustermann"
git push
```

## Aufgabe 0.3 (3 Punkte)

### Schritt 1 - Legen Sie die Datei an

Fügen Sie eine leere Datei namens `.gitlab-ci.yml` in das Unterverzeichnis
`blatt0` ein. Stellen Sie sicher, dass diese Datei keine andere Dateiendung
besitzt (beispielsweise `.txt` unter Windows).

Stellen Sie zunächst sicher den aktuellsten Stand des Repositorys zu
besitzen:

```bash
git pull
```

Fügen Sie die Datei dem Git-Repository hinzu und laden Sie auf den Remote hoch:

```bash
git add blatt0/.gitlab.ci.yml
git commit -m ".gitlab.ci.yml hinzugefügt"
git push
```

### Schritt 2 - Definieren Sie den Job

Stellen Sie zunächst sicher den aktuellsten Stand des Repositorys zu
besitzen:

```bash
git pull
```

Fügen Sie dann die folgende (beispielhafte) Job-Definition in die zuvor
angelegte `.gitlab-ci.yml`-Datei ein:

```yml
Hello World:
  image: registry.git.rwth-aachen.de/monticore/container-registry/gradle:7.4.2-jdk11
  script:
    - echo Prof. Bernhard Rumpe
    - echo Mathias Pfeiffer, M. Sc.
    - echo Hendrik Kausch, M. Sc.
    - echo Dipl.-Inform. Deni Raco
```

> **Korrektur**: Entgegen der Aussage aus dem Aufgabenblatt war es nicht nötig
> den Tag "`docker`" anzugeben. Die Angabe des Tags hat die Ausführung Ihres
> Jobs und die Bewertung allerdings nicht negativ beeinflusst. Interessierten
> Lesern sei die Gitlab-Dokumentation zu Runnern, speziell der [Abschnitt zu
> Tagging][tagging] empfohlen. 

Sie finden eine detailliertere Beschreibung der Syntax in unserem
[Selbstlernbaustein "Werkzeuge für die Softwareentwicklung"][selbstlern] und in
der [Gitlab-Dokumentation][gitlab]

[selbstlern]: https://moodle.rwth-aachen.de/course/view.php?id=24730
[gitlab]: https://docs.gitlab.com/ee/ci/
[tagging]: https://docs.gitlab.com/ee/ci/runners/configure_runners.html#use-tags-to-control-which-jobs-a-runner-can-run
