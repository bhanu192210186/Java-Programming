public class Preorder {
    static void preOrder(Node node)
    {
        if(node==null) return;
        System.out.println(node.data);
        preOrder(node.left);
        preOrder(node.right);
    }
    public static void main(String[] args) {
        Node root=new Node(1);
        root.left=new Node(2);
        root.right=new Node(3);
        root.left.right=new Node(4);
        root.right.left=new Node(5);
        System.out.println("Preorder");
        preOrder(root);
    }
}
class Node2
{
    int data;
    Node2 left;
    Node2 right;
    Node2(int value)
    {
        data=value;
        left=right=null;
    }
}
