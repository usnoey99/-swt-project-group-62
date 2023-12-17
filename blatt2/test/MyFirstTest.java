/* (c) https://github.com/MontiCore/monticore */
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.ArrayList;
import java.util.List;

//test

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

        List<List<Boolean>> solution_of_m = new ArrayList<>();
        solution_of_m.add(new ArrayList<>(List.of(true, true)));
        solution_of_m.add(new ArrayList<>(List.of(true, true)));

        var t = new TransitiveClosure();
        assertEquals(t.closure(m), solution_of_m);
  }

  @Test
  public void testIncorrectInput() {
        ArrayList<List<Boolean>> m = new ArrayList<>();
        m.add(new ArrayList<>(List.of(false, true, false)));
        m.add(new ArrayList<>(List.of(true, false)));

        ArrayList<Object> emptyList = new ArrayList<Object>();

        var t = new TransitiveClosure();
        assertEquals(t.closure(m), emptyList);
  }

}
