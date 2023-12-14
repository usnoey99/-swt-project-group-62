/* (c) https://github.com/MontiCore/monticore */
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TransitiveClosureTest {

  @Test
  public void testTransitiveClosure() {

    assertEquals(1, new TransitiveClosure().TransitiveClosureTest(1,1));
  }

}