import java.util.*;
public class Between {
      public String[] sandwiched(String[] words, int low, int high) 
      {
          ArrayList<String> chris = new ArrayList<>();
          for(String s : words)
          {
            int len = s.length();
            if(len >= low && len <= high)
                chris.add(s);
          }
          return chris.toArray(new String[0]);
      }
  }