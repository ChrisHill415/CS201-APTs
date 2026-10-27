import java.util.HashMap;
public class Consensus {
      public String consensus(String[] words){
          String done = "";
          HashMap<Character,Integer> chris = new HashMap<>();
          for(int i = 0; i < words[0].length(); i ++)
          {
            Character x = 'z';
            for(String s : words)
            {
                int abc = chris.getOrDefault(s.charAt(i), 0);
                chris.put(s.charAt(i),abc+1);
            }
            int max = 0;
            for(Character ch : chris.keySet())
            {
                if(chris.get(ch)>max)
                {
                    max = chris.get(ch);
                    x = ch;
                }
                else if(chris.get(ch)==max && ch < x)
                {
                    max = chris.get(ch);
                    x = ch;
                }
            }
            done += x;
            max = 0;
            chris.clear();
          }
          return done;
      }
  }