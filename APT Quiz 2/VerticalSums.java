import java.util.*;
import java.util.TreeMap;


public class VerticalSums {
        public int[] sums(TreeNode tree) {
            TreeMap<Integer,Integer> map = new TreeMap<>();

            helper(tree,0,map);
            int[] chris = new int[map.size()];
            int index = 0;
            for(int x : map.values())
            {
                chris[index] = x;
                index++;
            }
            return chris;
        }

        public void helper(TreeNode tree, int col, TreeMap<Integer,Integer> map)
        {
            if(tree == null) return;

            map.put(col, map.getOrDefault(col, 0) + tree.info);
            helper(tree.left, col-1,map);
            helper(tree.right,col+1,map);
        }
    }