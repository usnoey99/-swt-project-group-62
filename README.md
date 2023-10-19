<!-- (c) https://github.com/MontiCore/monticore -->
# Softwaretechnik - Projekt für die elektronischen Abgaben von Gruppe ${ID}

RWTH Aachen University - Lehrstuhl für Software Engineering

Prof. Bernhard Rumpe<br>
Mathias Pfeiffer, M. Sc.<br>
Hendrik Kausch, M. Sc.<br>
Dipl.-Inform. Deni Raco<br>

## Übersicht

Die Aufgabenblätter werden von den Organisatoren in den Unterordernen `Blatt X`
hochgeladen. Sie bearbeiten in dem jeweiligen Ordner das Blatt. Abgeben
erledigen Sie per Git. Eine Zusammenfassung:

Laden oder duplizieren (engl. "clone") Sie sich dieses Projekt auf ihren lokalen Rechner. Ersetzen Sie die `<ID>` in der jeweiligen URL:

```bash
# HTTPS (Nutzername + Passwort)
git clone https://git.rwth-aachen.de/se-student/ws2324/lectures/swt/project-group-<ID>.git
# SSH (für Fortgeschrittene)
git clone git@git.rwth-aachen.de:se-student/ws2324/lectures/swt/project-group-<ID>.git
```

Sagen Sie Git, dass es die neuen oder veränderten Dateien beachten soll:

```bash
git add Model.umlp Test.java build.gradle
```

"Commiten" Sie diese Dateien, also schreiben Sie die Dateien in das lokale
Repository. Sie können eine beliebige aber sinnvolle Nachricht angeben:

```bash
git commit -m 'Abgabe für Blatt X'
```

Laden Sie den Commit hoch, damit Ihre Teammitglieder und die Organisatoren die
Abgabe sehen können:

```bash
git push
```

**Sie können bis zur Deadline beliebig oft abgeben. Wir werden nur die letzte
Abgabe bewerten!**
