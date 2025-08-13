public class BST {
    static class Node4 {
        int data;
        Node4 left;
        Node4 right;

        Node4(int data) {
            this.data = data;
        }
    }
    public static boolean search(Node4 root,int key)
    {
        if(root==null)
        {
            return false;
        }
        if(root.data>key)
        {
            return search(root.left,key);
        }
        else if(root.data==key)
        {
            return true;
        }
        else
        {
            return search(root.right,key);
        }
    }
    public static Node4 insert(Node4 root, int val) {
        if (root == null) {
            root = new Node4(val);
            return root;
        }
        if (root.data > val) {
            root.left = insert(root.left, val);
        } else {
            root.right = insert(root.right, val);
        }
        return root;
    }

    public static void inorder(Node4 root) {
        if (root == null) {
            return;
        }
        inorder(root.left);
        System.out.println(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {
        int[] arr = {5, 2, 3, 6, 4, 7};
        Node4 root = null;
        for (int i = 0; i < arr.length; i++) {
            root = insert(root, arr[i]);
        }
        inorder(root);
        System.out.println(search(root,4));
    }
}