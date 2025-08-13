public class InOrder {
    static void Inorder(Node node)
    {
        if(node==null) return;
        Inorder(node.left);
        System.out.println(node.data);
        Inorder(node.right);
    }
    public static void main(String[] args) {
        Node root=new Node(1);
        root.left=new Node(2);
        root.right=new Node(3);
        root.left.right=new Node(4);
        root.right.left=new Node(5);
        System.out.println("Inorder");
        Inorder(root);
    }
}
class Node
{
    int data;
    Node left;
    Node right;
    Node(int value)
    {
        data=value;
        left=right=null;
    }
}
