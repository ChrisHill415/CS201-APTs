package APT9;
public class TreeCount {
        public int count(TreeNode tree) {
            if(tree == null) return 0;
            int total = count(tree.left);
            total += count(tree.right);
            return 1+ total;
        }
    }