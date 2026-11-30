
import java.util.HashSet;

public class TreeDistinct {
        
        public int distinct(TreeNode tree) {
            HashSet<Integer> set = new HashSet<>();
             getVal(tree,set);
            return set.size();
        }

        public void  getVal(TreeNode tree, HashSet<Integer> set) {
            if(tree == null) return;
            set.add(tree.info);
            getVal(tree.left,set);
            getVal(tree.right,set);
            
        }
    }