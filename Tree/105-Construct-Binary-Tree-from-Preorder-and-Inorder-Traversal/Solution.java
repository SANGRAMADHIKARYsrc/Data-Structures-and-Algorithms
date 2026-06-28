//solved by sangram
import java.util.HashMap;

class Solution {
    private int preIdx = 0;
    private HashMap<Integer, Integer> inorderMap = new HashMap<>();

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for (int i = 0; i < inorder.length; i++) {
            inorderMap.put(inorder[i], i);
        }
        return build(preorder, 0, inorder.length - 1);
    }

    private TreeNode build(int[] preorder, int inLeft, int inRight) {
        if (inLeft > inRight) return null;
        int rootVal = preorder[preIdx++];
        TreeNode root = new TreeNode(rootVal);
        int inIdx = inorderMap.get(rootVal);
        root.left = build(preorder, inLeft, inIdx - 1);
        root.right = build(preorder, inIdx + 1, inRight);
        return root;
    }
}
