/* (c) https://github.com/MontiCore/monticore */
import com.google.common.collect.Multimap;

import java.util.List;

public class TransitiveClosure {

  /**
   * Bildet die transitive Hülle eines Graphen.
   *
   * @param m die Adjazenzmatrix des Graphen.
   * @return die transitive Hülle des Graphen oder eine leere Multimap für
   * fehlerhafte Eingaben.
   */
  public Multimap<Integer, Integer> closure(Multimap<Integer, Integer> m) {
    int length = m.size();
    for (int i = 0; i < length; i++) {
      for (int j = 0; j < length; j++) {
        // Überprüfe, ob es eine Kante von i nach j gibt
        if (m.get(i).contains(j)) {
          for (int k = 0; k < length; k++) {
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
