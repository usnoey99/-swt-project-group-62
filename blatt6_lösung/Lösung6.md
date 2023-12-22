<!-- (c) https://github.com/MontiCore/monticore -->
# SWT - Lösung 6

(c) RWTH Aachen University - Lehrstuhl für Software Engineering

Prof. Bernhard Rumpe<br>
Mathias Pfeiffer, M. Sc.<br>
Hendrik Kausch, M. Sc.<br>
Dipl.-Inform. Deni Raco<br>

> **DEADLINE**: Dienstag, 12.12.2023 um 16:00

## Aufgabe 6.1 (4 Punkte)

Erweitern Sie das bereitgestellte UMLP-Modell ``Library`` in
[`Library.umlp`](Library.umlp). Dieses Modell soll besitzen:

* Eine Klasse `Book`
* Eine Klasse `Person`, welche die Attribute `age` (Typ: `int`) sowie zwei
  Attribute `firstname` und `lastname` (Typ: `String`) hat
* Eine Klasse `Address` mit einem Attribut `street` (Typ: `String`)
* Eine Assoziation `borrows` zwischen `Person` und `Book`, welche jeder Person
  erlaubt, eine beliebige Anzahl von Büchern auszuleihen

```umlp
umlp Library {

  class Book;

  class Person {
    int age;
    String firstname;
    String lastname;
  }

  class Address {
    String street;
  }

  association borrows [1] Person -> Book [*];
}
```

## Aufgabe 6.2 (2 Punkte)

Für die Büchereiverwaltung werden zusätzliche Informationen über die Bücher und
die Personen, die diese ausleihen, benötigt. Ergänzen Sie dazu die Klasse `Book`
wie folgt:

* Ein Attribut `title` (Typ: `String`)
* Ein Attribut `borrowDate` (Typ: `java.time.LocalDate`)

Fügen Sie weiter eine Assoziation `mainResidence` zwischen `Person`
und `Address` hinzu, welche jeder Person genau eine Adresse zuweist.


```umlp
umlp Library {

  class Book {
    String title;
    java.time.LocalDate borrowDate;
  }

  ...

  association mainResidence [*] Person -> Address [1];
}
```

## Aufgabe 6.3 (1 Punkt)

Ergänzen Sie in Ihrem Modell:

* ein Attribut `fullname` (Typ: `String`) mit dem Modifier _derived_ in der
  Klasse `Person`
* ein Attribut `dueDate` (Typ: `java.time.LocalDate`) mit dem Modifier
  _derived_ in der Klasse `Book`

```umlp
umlp Library {

  class Book {
    ...
    /java.time.LocalDate dueDate;
  }

  class Person {
    ...
    /String fullname;
  }
}
```

## Aufgabe 6.4 (2 Punkte)

Implementieren Sie nun die beiden in der vorherigen Aufgabe erstellten Attribute
`dueDate` und `fullname`, indem Sie mit dem TOP-Mechanismus die Klassen `Book`
und `Person` erweitern. Orientieren Sie sich dabei an folgenden Anforderungen:

* Der `fullname` besteht aus den `firstname` und dem `lastname` durch ein
  Leerzeichen getrennt
* Die Ausleihzeit eines Buches in der Bücherei beträgt 3 Monate ab Ausleihpunkt
  (`borrowDate`)

```java
package library;

public class Person extends PersonTOP {

  @Override
  public String getFullname () {
    // Aufgabe 6.4
    return getFirstname() + " " + getLastname();
  }
}
```

```java
package library;

import java.time.temporal.ChronoUnit;

public class Book extends BookTOP {

  @Override
  public java.time.LocalDate getDueDate () {
    // Aufgabe 6.4
    return getBorrowDate().plus(3, ChronoUnit.MONTHS);
  }

}
```
