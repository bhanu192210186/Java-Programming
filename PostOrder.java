public class PostOrder {
    static void postOrder(Node3 node)
    {
        if(node==null) return;
        postOrder(node.left);
        postOrder(node.right);
        System.out.println(node.data);
    }
    public static void main(String[] args) {
        Node3 root=new Node3(1);
        root.left=new Node3(2);
        root.right=new Node3(3);
        root.left.right=new Node3(4);
        root.right.left=new Node3(5);
        System.out.println("Preorder");
        postOrder(root);
    }
}
class Node3
{
    int data;
    Node3 left;
    Node3 right;
    Node3(int value)
    {
        data=value;
        left=right=null;
    }
}
