package library;

public class Book extends BookTOP {

  @Override
  public java.time.LocalDate getDueDate () {
    // Hier korrekte Implementierung liefern
    return getBorrowDate().plusMonths(3);
  }
}