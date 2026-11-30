
import java.util.*;


public class LeafCollector {
        private List<List<String>> list;

        public int height(TreeNode t)
        {
            if(t == null ) return -1;
            int h = 1 + Math.max(height(t.left), height(t.right));
            if(h == list.size()) {
                list.add(new ArrayList<>());
            }
            list.get(h).add(""+t.info);

            return h;
        }
        public String[] getLeaves(TreeNode tree) {
            
            list = new ArrayList<>();
            

            height(tree);
            String[] chris = new String[list.size()];
            for(int i = 0; i < list.size(); i ++)
            {
                chris[i] = String.join(" ", list.get(i));
            }

            return chris;
        }
    }