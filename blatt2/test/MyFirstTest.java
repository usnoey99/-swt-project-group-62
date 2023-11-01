/* (c) https://github.com/MontiCore/monticore */
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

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
        System.out.println(t.closure(m));
  }

}
