/* (c) https://github.com/MontiCore/monticore */
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GcdTest {

  @Test
  public void testGcd() {
    assertEquals(1, new Gcd().gcd(0,1));
  }

}