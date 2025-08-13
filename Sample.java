import java.util.*;
public class Sample {
    public static void main(String[] args) {
        Node1 root=new Node1(1);
        root.left=new Node1(2);
        root.right=new Node1(2);
        root.left.right=new Node1(2);
        root.right.left=new Node1(2);
        if(root!=null)
        {
            System.out.println("tree created");
        }
        else
        {
            System.out.println("tree not created");
        }
    }
}
class Node1
{
    int data;
    Node1 left;
    Node1 right;
    Node1(int value)
    {
        data=value;
        left=right=null;
    }
}
