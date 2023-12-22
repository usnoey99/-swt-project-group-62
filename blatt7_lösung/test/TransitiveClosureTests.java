/* (c) https://github.com/MontiCore/monticore */

import com.google.common.collect.Multimap;
import com.google.common.collect.MultimapBuilder;
import org.junit.jupiter.api.Test;

import java.util.Collection;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TransitiveClosureTests {

  TransitiveClosure t = new TransitiveClosure();

  /**
   * Dieser Test hat auch in der (fehlerhaften) Version 1.0 funktioniert und
   * Coverage erreicht. Leider war das nur Zufall, da für diese Eingabe die
   * Grösse der Matrix und die Grösse der MultiMap gleich waren.
   */
  @Test
  public void testTransitiveClosure() {
    // Erstellt eine (leere) MultiMap
    Multimap<Integer, Integer> m =
        MultimapBuilder.treeKeys().arrayListValues().build();

    /*
     * 0 -> 1 -> 0
     */
    m.get(0).add(1);
    m.get(1).add(0);

    Multimap<Integer, Integer> res = t.closure(m);

    // Kante von 0 zu {1,0}
    assertEquals(List.of(1,0), res.get(0));
    // Kante von 1 zu {0,1}
    assertEquals(List.of(0,1), res.get(1));
  }

  /**
   * Dieser Test funktioniert nur für die gefixte Version 2.0 der
   * {@®link TransitiveClosure}.
   */
  @Test
  public void testTransitiveClosureExtended() {
    // Erstellt eine (leere) MultiMap
    Multimap<Integer, Integer> m =
        MultimapBuilder.treeKeys().arrayListValues().build();

    /*
     * 0 -> 1 -> 2
     */
    m.get(0).add(1);
    m.get(1).add(2);

    Multimap<Integer, Integer> res = t.closure(m);

    // 0 -> 1,2
    assertEquals(List.of(1,2), res.get(0));
    // 1 -> 2
    assertEquals(List.of(2), res.get(1));
    // 2 -> {}
    assertEquals(List.of(), res.get(2));
  }

}
