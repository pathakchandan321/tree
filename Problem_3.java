package tree.BinarySeaarchTree;

class Node{
    int data;
    Node left,right;
    Node(int data){
        this.data=data;
        this.left=null;
        this.right=null;
    }
}

class BinarySearchTree{
    public static Node insertNode(Node root,int data){
        if (root==null)
            return new Node(data);
        //Node newNode=new Node(data);
        if (data< root.data)
            root.left=insertNode(root.left,data);
        if (data>root.data)
            root.right=insertNode(root.right,data);
        return root;
    }
    public static Node buildTree(int[] nodes){
        Node root=null;
        for (int val:nodes){
            if (val != -1){
                root=insertNode(root,val);
            }
        }
        return root;
    }


    public static void inOrder(Node root){
        if (root==null){
            return;
        }
        inOrder(root.left);
        System.out.print(root.data+" ");
        inOrder(root.right);
    }
}
public class Problem_3 {
    public static void main(String[] args) {
        int[] nodes={1,2,3,-1,-1,5,8,9,-1,-1};
        Node root=BinarySearchTree.buildTree(nodes);
        BinarySearchTree.inOrder(root);
    }
}
