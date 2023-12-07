package library;

public class Book extends BookTOP {

  // Nach Bearbeitung von Aufgabe 6.3 die folgende Zeile einkommentieren:
  @Override
  public java.time.LocalDate getDueDate () {
    // Aufgabe 6.4: Hier korrekte Implementierung liefern
    
    return java.time.LocalDate.now().plusMonths(3);
  }

}