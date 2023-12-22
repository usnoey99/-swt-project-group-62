package library;

public class Person extends PersonTOP {

  @Override
  public String getFullname () {
    // Hier korrekte Implementierung liefern
    return getFirstname() + " " + getLastname();
  }
}