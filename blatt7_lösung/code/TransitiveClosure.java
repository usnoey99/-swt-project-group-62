/* (c) https://github.com/MontiCore/monticore */
import com.google.common.collect.Multimap;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * @author Mathias Pfeiffer
 * @version 2.0
 */
public class TransitiveClosure {

  /**
   * Bildet die transitive Hülle eines Graphen.
   *
   * @param m die Adjazenzmatrix des Graphen.
   * @return die transitive Hülle des Graphen oder eine leere Multimap für
   * fehlerhafte Eingaben.
   */
  public Multimap<Integer, Integer> closure(Multimap<Integer, Integer> m) {
    // Die Grösse der Matrix ergibt sich durch den höchsten genannten Knoten,
    // nicht, wie in Version 1.0 fälschlicherweise angenommen, die Grösse der
    // MultiMap
    int lastNode = Math.max(Collections.max(m.keys()),
        Collections.max(m.values()));
    for (int i = 0; i <= lastNode; i++) {
      for (int j = 0; j <= lastNode; j++) {
        // Überprüfe, ob es eine Kante von i nach j gibt
        if (m.get(i).contains(j)) {
          for (int k = 0; k <= lastNode; k++) {
            // Überprüfe, ob es eine Kante von j nach k gibt
            if (m.get(j).contains(k)) {
              // Füge eine Kante von i nach k ein, falls nicht schon vorhanden
              if(!m.get(i).contains(k)) {
                m.get(i).add(k);
              }
            }
          }
        }
      }
    }

    // Gibt die komplettierte Adjazenzmatrix zurück
    return m;
  }
}
