import java.util.*;
public class SortedFreqs {
      public int [] freqs(String[] data) {
        TreeMap<String,Integer> chris = new TreeMap<>();
          for(String x : data)
          {
            chris.put(x, 1+ chris.getOrDefault(x, 0));
          }
          int[] ret = new int[chris.size()];
          int a = 0;
          for(int x : chris.values())
          {
            ret[a] = x;
            a++;
          }
          return ret;
              }
   }