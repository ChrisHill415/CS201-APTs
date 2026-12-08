import java.util.*;
public class FindPath {

    ArrayList<String> myList = new ArrayList<>();
    public String path(TreeNode root, int target)
    {
        allPaths(root,target,"");
        if(myList.size() == 0)
        {
        return "nopath";
    }
        Collections.sort(myList,Comparator.comparing(String::length));
        return myList.get(0);
}

    private void allPaths(TreeNode root, int target, String path)
    {
        if(root == null) return;
        if(root.info == target) {
            myList.add(path);
        }
        allPaths(root.left,target, path +"0");
        allPaths(root.right, target, path + "1");
    }
    
}
