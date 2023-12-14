/* (c) https://github.com/MontiCore/monticore */
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GcdTest {

  @Test
  public void testGcd() {
    assertEquals(5, new Gcd().gcd(5,10));
    assertEquals(10, new Gcd().gcd(0,10));
  }

}