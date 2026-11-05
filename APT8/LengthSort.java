import java.util.*;
public class LengthSort {
      public String[] rearrange(String[] values){
           List<String> chris = new ArrayList<>(Arrays.asList(values));
           chris.sort(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()));
           return chris.toArray(new String[0]);
      }
  }