package DSA;

// model class of product
class productf {
    int pID;
    String pName;
    double pPrice;

    productf(int id, String name, double pric) {
        this.pID = id;
        this.pName = name;
        this.pPrice = pric;
    }

    public String displayDetails() {
        return "Product ID: " + pID + ", Product Name: " + pName + ", Product Price: " + pPrice;
    }
}

// tree node class
class prodcutTreeNode {
    productf data;
    prodcutTreeNode right, left;

    prodcutTreeNode(productf d) {
        this.data = d;
        right = null;
        left = null;
    }
}

// BST class (this one is public, so filename must be productBST.java)

public class productBST {
    static prodcutTreeNode root = null;

    public prodcutTreeNode insert(prodcutTreeNode root, productf obj) {
        if (root == null) {
            return new prodcutTreeNode(obj);
        }
        if (obj.pPrice > root.data.pPrice) {
            root.right = insert(root.right, obj);
        } else {
            root.left = insert(root.left, obj);
        }
        return root;
    }

    public void inorder(prodcutTreeNode root) {
        if (root == null)
            return;
        inorder(root.left);
        System.out.println(root.data.displayDetails());
        inorder(root.right);
    }

    public static void main(String[] args) {
        productBST p = new productBST();
        productf p1 = new productf(23, "Sanwal", 324);
        productf p2 = new productf(24, "Laptop", 224);
        productf p3 = new productf(24, "Laptop", 224);
        productf p4 = new productf(25, "Mobile", 124);
        root = p.insert(root, p1);
        root = p.insert(root, p2);
        root = p.insert(root, p3);

        System.out.println("Inorder Traversal (sorted by price):");
        p.inorder(root);
    }
}
