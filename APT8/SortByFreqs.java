import java.util.*;

public class SortByFreqs {
      public String[] sort(String[] data) {
        Map<String, Integer> map = new TreeMap<>();
        for(String s : data)
        {
            map.put(s,  1 + map.getOrDefault(s, 0));
        }
          List<String> list = new ArrayList<>(map.keySet());
         String[] ret = list.toArray(new String[0]);
         
         
         Arrays.sort(ret,(a,b)->map.get(b)-map.get(a));
         return ret;
      }
   }