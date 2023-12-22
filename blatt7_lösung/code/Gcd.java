/* (c) https://github.com/MontiCore/monticore */
public class Gcd {

  /**
   * Berechnet den größten gemeinsamen Teiler zweier Zahlen
   *
   * @param a die erste Zahl
   * @param b die zweite Zahl
   * @return den größten gemeinsamen Teiler beider Zahlen.
   */
  public int gcd(int a, int b) {
    if (a == 0) {
      return Math.abs(b);
    }

    while (b != 0) {
      int h = a % b;
      a = b;
      b = h;
    }
    return Math.abs(a);
  }

}
