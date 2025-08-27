package DSA;

class product {
    int pID;
    String pName;
    double pPrice;

    product(int id, String name, double pric) {
        this.pID = id;
        this.pName = name;
        this.pPrice = pric;
    }
    public String displayDetails() {
        return "Product ID: " + pID + ", Product Name: " + pName + ", Product Price: " + pPrice;
    }
}

class productTreeNode {
    product data;
    productTreeNode right, left;
    productTreeNode(product d) {
        this.data = d;
        right = left = null;
    }
}
 
public class productBSTt {
    static productTreeNode root = null;
    public productTreeNode insert(productTreeNode root, product obj) {
        if (root == null) {
            return new productTreeNode(obj);
        }
        if (obj.pPrice > root.data.pPrice) {
            root.right = insert(root.right, obj);
        } else {
            root.left = insert(root.left, obj);
        }
        return root;
    }

    public void inorder(productTreeNode root) {
        if (root == null)
            return;
        inorder(root.left);
        System.out.println(root.data.displayDetails());
        inorder(root.right);
    }

    public void postOrder(productTreeNode root) {
        if (root == null) {
            return;
        }
        postOrder(root.left);
        postOrder(root.right);
        System.out.println("Root Data: " + root.data.displayDetails());
    }

    public static void main(String[] args) {
        productBSTt p = new productBSTt();
        product p1 = new product(23, "Sanwal", 324);
        product p2 = new product(24, "Laptop", 224);
        product p3 = new product(25, "Mobile", 124);

        root = p.insert(root, p1);
        root = p.insert(root, p2);
        root = p.insert(root, p3);

        System.out.println("Inorder Traversal (sorted by price):");
        p.inorder(root);
        System.out.println("\nPostOrder Traversal:");
        p.postOrder(root);
    }
}
