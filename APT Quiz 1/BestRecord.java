import java.util.HashMap;
public class BestRecord {
      public String best(String[] games) {
        HashMap<String,Integer> records = new HashMap<>();
        for(String s : games)
        {
            String[] win = s.split("-");
            records.put(win[0],records.getOrDefault(win[0],0)+1);
            records.put(win[1],records.getOrDefault(win[1],0)-1);
        }
        int max = Integer.MIN_VALUE;
        String team = "";
          for(String x : records.keySet())
          {
                if(records.get(x) > max)
                {
                    max = records.get(x);
                    team = x;
                }
          }
          return team + ":" + max;
      }
  }