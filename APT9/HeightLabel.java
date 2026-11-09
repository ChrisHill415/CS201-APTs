
public class HeightLabel {
        public TreeNode rewire(TreeNode t) {
            if(t == null) return null;
            TreeNode a = rewire(t.left);
            TreeNode b = rewire(t.right);
            int height = 0;
            int l = 0;
            int r = 0;
            if(a != null)
                l = a.info; 
                
            if(b != null)
                r = b.info; 
            
            height = 1 + Math.max(l,r);
            return new TreeNode(height,a,b);
        }
    }