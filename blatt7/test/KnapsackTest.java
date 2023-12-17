/* (c) https://github.com/MontiCore/monticore */
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.List;
import java.util.Optional;
public class KnapsackTest {

  //@Test
  public void testKnapsack() {
    List<Integer> x = List.of(1, 2, 3, 4, 5);
    List<Integer> y = List.of(4, 5, 6, 7, 8);
    assertEquals(Optional.of(22), new Knapsack().solveKnapsack(x, y, 10));
    assertEquals(Optional.empty(), new Knapsack().solveKnapsack(x, y, 0));
    List<Integer> z = List.of(4, 5, 6, 7);
    assertEquals(Optional.empty(), new Knapsack().solveKnapsack(x, z, 10));


  }

}