package library;

public class Person extends PersonTOP {

  // Nach Bearbeitung von Aufgabe 6.3 die folgende Zeile einkommentieren:
  @Override
  public String getFullname (String firstname, String lastname) {
    // Aufgabe 6.4: Hier korrekte Implementierung liefern
    fullname = firstname + " " + lastname;
    return fullname;

    //fullname = this.firstname + ' ' + this.lastname
    //return fullname;
  }
}