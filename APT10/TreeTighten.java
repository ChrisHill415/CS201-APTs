
public class TreeTighten {
        public TreeNode tighten(TreeNode t) {
            if(t == null) return null;
            if((t.left == null && t.right == null))  
            {
                return t;
            }
            else if (t.left != null && t.right != null)
            {
                t.left = tighten(t.left);
                t.right = tighten(t.right);
            }
            else
            {
                if(t.left == null)
                {
                    return tighten(t.right);
                }
                else
                {
                    return tighten(t.left);
                }
            }
            return t;
        }
    }