/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

public class Codec {
    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        encode(root, sb);
        return sb.toString();
    }

    private void encode(TreeNode node, StringBuilder sb) {
        if (node == null) {
            sb.append("#,");
            return;
        }
        sb.append(node.val).append(',');
        encode(node.left, sb);
        encode(node.right, sb);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] str = data.split(",");
        int[] index = {0};
        return decode(str, index);
    }

    private TreeNode decode(String[] data, int[] index){
        if(data[index[0]].equals("#")){
            index[0]++;
            return null;
        }
        TreeNode node = new TreeNode(Integer.parseInt(data[index[0]]));
        index[0]++;
        node.left = decode(data,index);
        node.right = decode(data,index);
        return node;
    }
}
