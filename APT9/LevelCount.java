public class LevelCount {
        public int count(TreeNode t, int level) {
            if(t == null) return 0;
            if(level == 0) return 1;
            int total = count(t.left, level-1);
            total += count(t.right, level-1);
            return total;
        }
    }