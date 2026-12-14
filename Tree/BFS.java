//use this when the answer lies near the root
// use this when we have to operations/search level by level


/*Facts
1. We always start from the root node
2. We can access the children of a node 
3.We have to store the nodes in a queue to process them level by level
4. Print the node and add its children to the queue
*/

import java.util.*;

import javax.swing.tree.TreeNode;


public class BFS{
    public static void main(String[] args) {
        
    }
      private static class Node {
    int value;
    Node left;
    Node right;

    public Node(int value) {
      this.value = value;
    }
  }

  private Node root;
    public void bfs(Node root){
        Queue<Node> q=new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            Node temp=q.poll();
            System.out.print(temp.value+" ");
            if(temp.left!=null){
                q.add(temp.left);
            }
            if(temp.right!=null){
                q.add(temp.right);
            }
        }
    }

    //LEETCODE 102. Binary Tree Level Order Traversal
    //https://leetcode.com/problems/binary-tree-level-order-traversal/
    public static List<List<Integer>> bfs(TreeNode root){
        Queue <TreeNode> q= new LinkedList<>();
        
        List <List<Integer>> res=new ArrayList<>();
        if(root==null)return res;
        q.add(root);
        while(!q.isEmpty()){
            List<Integer> level=new ArrayList<>();
            int levelSize=q.size();
            for(int i=0;i<levelSize;i++){
                TreeNode curr=q.poll();
                level.add(curr.val);
            if(curr.left!=null){
                q.add(curr.left);
            }
            if(curr.right!=null){
                q.add(curr.right);
            }
            }
            res.add(level);

        }
        return res;
    }

}