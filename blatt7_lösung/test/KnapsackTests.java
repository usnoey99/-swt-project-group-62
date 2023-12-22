/* (c) https://github.com/MontiCore/monticore */

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class KnapsackTests {

  Knapsack k = new Knapsack();

  @Test
  public void testUnterschiedlicheLaenge() {
    List<Integer> weights = List.of(1);
    List<Integer> values = List.of(1, 2);
    int bound = 1;
    Optional<Integer> result = k.solveKnapsack(weights, values, bound);
    assertTrue(result.isEmpty());
  }

  /**
   * Ohne diesen Test fehlt die Betrachtung des Falls "bound <= 0"
   * (keine Branch-Coverage)
   */
  @Test
  public void testBoundNull() {
    List<Integer> weights = List.of(1);
    List<Integer> values = List.of(1);
    int bound = 0;
    Optional<Integer> result = k.solveKnapsack(weights, values, bound);
    assertTrue(result.isEmpty());
  }

  @Test
  public void testPassendUndWertsteigernd() {
    List<Integer> weights = List.of(1);
    List<Integer> values = List.of(2);
    int bound = 1;
    Optional<Integer> res = k.solveKnapsack(weights, values, bound);
    assertEquals(2, res.get());
  }

  /**
   * Das zweite Element würde auch passen, aber der Wert wäre geringer!
   */
  @Test
  public void testPassendAberNichtWertsteigernd() {
    List<Integer> weights = List.of(1, 1);
    List<Integer> values = List.of(1, 2);
    int bound = 1;
    Optional<Integer> res = k.solveKnapsack(weights, values, bound);
    assertEquals(2, res.get());
  }

}
