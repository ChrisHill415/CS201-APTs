 import java.util.Arrays;
 import java.util.HashSet;

 
 public class StringCuts {
     public String[] filter(String[] list, int minLength) {

        int size = 0;
        HashSet<String> filtered = new HashSet<>(Arrays.asList(list));
        for(String x : filtered)
        {
            if(x.length() >= minLength)
            {
                size++;
            }
        }
        String[] fin = new String[size];
        size = 0;
        for(String x : filtered)
        {
            if(x.length() >= minLength)
            {
                fin[size] = x;
                size++;
            }
        }



        
         return fin;
     }
 }