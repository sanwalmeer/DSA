package DSA;

public class treeNode {
    int data;
    treeNode right, left;

    treeNode(int d) {
        data = d;
        right = null;
        left = null;
    }
}

class BinarySearchTreeLinklist {

    static treeNode root = null;

    // treenode ------we are passing this as a BST
    // value======New value which are inert into BST
    public treeNode insert(treeNode root, int value) {
        if (root == null) {
            root = new treeNode(value);
            return root;
        }
        if (value > root.data) {
            root.right = insert(root.right, value);
        } else {
            root.left = insert(root.left, value);

        }
        return root;
    }

    // print
    public void inOrder(treeNode root) {
        if (root == null) {
            return;
        }
        inOrder(root.left);
        System.out.println("Root data   " + root.data);
        inOrder(root.right);
    }

    public void PrOrder(treeNode root) {
        if (root == null) {
            return;

        }
        System.out.println("Root data   " + root.data);

        PrOrder(root.left);
        PrOrder(root.right);

    }

    public void PostOrder(treeNode root) {
        if (root == null) {
            return;
        }
        System.out.println("Root data   " + root.data);
        PostOrder(root.left);
        PostOrder(root.right);

    }

    public int max(treeNode root) {
        if (root == null) {
            System.out.println("Tree Empty");
            return 0;
        }
        treeNode current = root;
        while (current.right != null) {
            current = current.right;
        }
        System.out.println("Maximum Number is in tree " + current.data);
        return current.data;
    }

    public int min(treeNode root) {
        if (root == null) {
            System.out.println("Tree Empty");
            return 0;
        }
        treeNode current = root;
        while (current.left != null) {
            current = current.left;
        }
        System.out.println("Minimum  Number is in tree " + current.data);
        return current.data;
    }

    public static void main(String[] args) {
        BinarySearchTreeLinklist b = new BinarySearchTreeLinklist();
        root = b.insert(root, 23);
        root = b.insert(root, 54);
        root = b.insert(root, 90);
        root = b.insert(root, 40);
        root = b.insert(root, 10);
        System.out.println("Thses are Inorder Element");
        b.inOrder(root);
        System.out.println("These are Pre Order Element");
        b.PrOrder(root);
        System.out.println("These are PostOrder element");
        b.PostOrder(root);
        b.max(root);
        b.min(root);
    }
}
