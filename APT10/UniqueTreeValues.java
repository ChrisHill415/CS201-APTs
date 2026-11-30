import java.util.*;

public class UniqueTreeValues {

        Set<Integer> test = new TreeSet<>();
        public int[] unique(TreeNode root) {
            doWork(root);
            
            int[] res = new int[test.size()];
            int i = 0;
            for(int x : test)
            { 
                res[i] = x;
            i++;
            }
                return res;
        }

        private void doWork(TreeNode root)
        {
            if(root == null) return;
            if(!test.contains(root.info)) test.add(root.info);
            doWork(root.left);
            doWork(root.right);
        } 
    }