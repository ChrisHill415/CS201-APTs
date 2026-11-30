import java.util.*;
public class LeafTrails {

        Map<Integer,String> myMap = new TreeMap<>();
        public String[] trails(TreeNode tree) {
            doPaths(tree,"");
            String[] ret = myMap.values().toArray(String[]::new);
            return ret;
            
        }
        private void doPaths(TreeNode tree, String path) {
            if(tree == null) return;

            if(tree.left == null && tree.right == null)
            {
                myMap.put(tree.info,path);
            }
            doPaths(tree.left, path +"0");
            doPaths(tree.right, path +"1");
        }
    }

