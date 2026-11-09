import java.util.*;
public class TournamentRanker  {
      public String[] rankTeams(String[] names, String[] lostTo) {
        Map<String,Integer> map = new TreeMap<>();
        for(String s :lostTo)
        {
            if(!s.isEmpty())
                map.put(s, 1+ map.getOrDefault(s, 0));
        }
        Map<String,String> parent = new TreeMap<>();
        for(int i = 0; i < names.length; i++)
        {
            parent.put(names[i],lostTo[i]);
        }
        Comparator<String> comp = new Comparator<String>() {
            @Override 
            public int compare(String a, String b) {
                if (a.equals(b)) {
                    return 0;
                }

                int wa = map.getOrDefault(a, 0);
                int wb = map.getOrDefault(b, 0);

                if (wa != wb) {
                    return wb - wa;
                }

                return compare(parent.get(a), parent.get(b));
            }
        };
        Arrays.sort(names, comp);
        return names;
      }
    
   

    
}