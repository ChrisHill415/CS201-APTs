
import java.util.TreeMap;
import java.util.*;
import javax.swing.tree.TreeNode;

public class ScoreSort {
      public String[] rank(String[] names, ListNode scores) {
        TreeMap<String, Integer> map = new TreeMap<>();
        int index = 0;
          while (scores != null)
          {
            map.put(names[index], map.getOrDefault(names[index], 0)+scores.info);
            scores = scores.next;
            index++;
          }
          String[] fin = map.keySet().toArray(new String[0]);
          
          Arrays.sort(fin,(a,b) -> map.get(b)-map.get(a));
          return fin;
      }

  }