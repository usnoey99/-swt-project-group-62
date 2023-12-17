/* (c) https://github.com/MontiCore/monticore */
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.google.common.collect.Multimap;
import com.google.common.collect.ArrayListMultimap;

public class TransitiveClosureTest {

  //@Test
  public static void main(String[] args) {
    
    Multimap <Integer, Integer> mp = ArrayListMultimap.create();
    mp.put(1, 2);
    mp.put(1, 3);
    mp.put(1, 4);
    mp.put(2, 4);
    mp.put(2, 5);
    mp.put(3, 2);
    mp.put(3, 5);
    mp.put(4, 5);
    mp.put(5, 4);

    Multimap <Integer, Integer> mp2 = ArrayListMultimap.create();
    mp2.put(1, 2);
    mp2.put(1, 3);
    mp2.put(1, 4);
    mp2.put(1, 5);
    mp2.put(2, 4);
    mp2.put(2, 5);
    mp2.put(3, 2);
    mp2.put(3, 3);
    mp2.put(3, 4);
    mp2.put(3, 5);
    mp2.put(4, 4);
    mp2.put(4, 5);
    mp2.put(5, 4);
    
    assertEquals(mp2, new TransitiveClosure().TransitiveClosureTest(mp));
  }

}