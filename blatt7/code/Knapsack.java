/* (c) https://github.com/MontiCore/monticore */
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Knapsack {

  /**
   * Löst eine gegebene Knapsack-Problem-Instanz und gibt den maximalen
   * Nutzwert zurück, der mit den gegebenen Objekten und der Kapazität
   * erreicht werden kann.
   *
   * @param weights Eine Liste an Gewichten, wobei der i-te Eintrag das
   *                Gewicht des i-ten Objektes darstellt.
   * @param values  Eine Liste an Nutzwerten, wobei der i-te Eintrag den
   *                Nutzwert des i-ten Objektes darstellt.
   * @param bound   Die Kapazität des Knapsacks.
   * @return Den maximalen Nutzwert, der mit den Objekten und der Kapazität
   * erreicht werden kann.
   */
  public Optional<Integer> solveKnapsack(List<Integer> weights, List<Integer> values, int bound) {
    // Überprüfe, ob die Eingabe syntaktisch korrekt ist
    if (weights.size() != values.size() || bound <= 0) {
      return Optional.empty();
    }

    int numberOfObjects = weights.size();

    // Initialisiere mit 0 für alle Einträge
    List<List<Integer>> r = new ArrayList<>();
    for (int i = 0; i <= numberOfObjects; i++) {
      r.add(new ArrayList<>(bound + 1));
      for (int j = 0; j <= bound; j++) {
        r.get(i).add(0);
      }
    }

    for (int i = numberOfObjects - 1; i >= 0; i--) {
      for (int j = i; j <= bound; j++) {
        // Prüfe, ob aktuelles Objekt passt
        if (weights.get(i) <= j) {
          int valWithI = values.get(i) + r.get(i + 1).get(j - weights.get(i));
          int valWithoutI = r.get(i + 1).get(j);

          // Maximiere den Wert
          if (valWithI > valWithoutI) {
            r.get(i).set(j, valWithI);
          } else {
            r.get(i).set(j, valWithoutI);
          }
        } else {
          r.get(i).set(j, r.get(i + 1).get(j));
        }
      }
    }

    // Gebe den maximal erreichbaren Wert zurück
    return Optional.of(r.get(0).get(bound));
  }
}
