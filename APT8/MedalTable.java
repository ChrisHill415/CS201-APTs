import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

public class MedalTable {
   public String[] generate(String[] results) {
     Map<String,int[]> medals = new TreeMap<>();
     for(String s : results)
     {
        String[] count = s.split(" ");
        for (int i = 0; i < 3; i++) {
            medals.putIfAbsent(count[i], new int[3]);
            int[] counter = medals.get(count[i]);
            counter[i] += 1;
            
        }
     }
     String[] test = new String[medals.size()];

     int a = 0;
     for(String s : medals.keySet())
     {
        test[a] = s + " " + medals.get(s)[0] + " "+medals.get(s)[1] + " " + medals.get(s)[2];

        
        a++;
     }
Arrays.sort(test, Comparator.comparingInt((String s) 
-> -Integer.parseInt(s.split(" ")[1])).thenComparingInt(s -> -Integer.parseInt(s.split(" ")[2])).thenComparingInt(s -> -Integer.parseInt(s.split(" ")[3])));
     return test;
   }
}