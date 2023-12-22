/* (c) https://github.com/MontiCore/monticore */

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GcdTests {

  Gcd g = new Gcd();

  @Test
  public void testArgumentZero() {
    assertEquals(1, g.gcd(0, 1));
  }

  @Test
  public void testWhileLoop() {
    assertEquals(1, g.gcd(1, 1));
  }

}
