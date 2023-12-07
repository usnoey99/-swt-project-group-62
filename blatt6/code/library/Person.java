package library;

public class Person extends PersonTOP {

  // Nach Bearbeitung von Aufgabe 6.3 die folgende Zeile einkommentieren:
  @Override
  public String getFullname () {
    // Aufgabe 6.4: Hier korrekte Implementierung liefern
    
    fullname = this.firstname + ' ' + this.lastname;
    return fullname;
  }
}