/* (c) https://github.com/MontiCore/monticore */
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Disabled;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MyFirstTest {

  /**
   * Überprüft die korrekte Funktionsweise der Berechnung der transitiven
   * Hülle anhand eines simplen Beispiels.
   */
  @Test
  public void testSimple() {
    /*
     * / 0, 1 \
     * \ 1, 0 /
     */
    ArrayList<List<Boolean>> m = new ArrayList<>();
    m.add(new ArrayList<>(List.of(false, true)));
    m.add(new ArrayList<>(List.of(true, false)));

    var t = new TransitiveClosure();
    var res = t.closure(m);

    assertTrue(res.get(0).get(0), "Kante 0->0 erwartet");
    assertTrue(res.get(1).get(0), "Kante 1->0 erwartet");
    assertTrue(res.get(0).get(1), "Kante 0->1 erwartet");
    assertTrue(res.get(1).get(1), "Kante 1->1 erwartet");
  }

  @Test
  public void testIncorrectInput() {
    /*
     * [ 0, 1 ]
     */
    ArrayList<List<Boolean>> m = new ArrayList<>();
    m.add(new ArrayList<>(List.of(false, true)));

    var t = new TransitiveClosure();
    var res = t.closure(m);

    assertTrue(res.isEmpty(), "Leere Rückgabe erwartet");
  }

}
