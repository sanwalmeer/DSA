package DSA;

class Product {
    int pid;
    String pname;
    int pPrice;

    Product(int id, String n, int pr) {
        this.pid = id;
        this.pname = n;
        this.pPrice = pr;
    }

    public String displayDetails() {
        return "ID: " + pid + "  Name: " + pname + "  Price: " + pPrice;
    }
}

class ProductTreeNode {
    Product data;
    ProductTreeNode right, left;

    ProductTreeNode(Product d) {
        data = d;
        right = null;
        left = null;
    }
}

public class BstLL {
    static ProductTreeNode root = null;

    public ProductTreeNode insert(ProductTreeNode root, Product pobject) {
        if (root == null) {
            return new ProductTreeNode(pobject);
        }
        if (pobject.pPrice < root.data.pPrice) {
            root.left = insert(root.left, pobject);
        } else {
            root.right = insert(root.right, pobject);
        }
        return root;
    }

    void displayAll(ProductTreeNode root) {
        if (root == null)
            return;
        displayAll(root.left);
        System.out.println(root.data.displayDetails());
        displayAll(root.right);
    }

    void displayMinPrice(ProductTreeNode root) {
        if (root == null) {
            System.out.println("Tree is Empty");
            return;
        }
        while (root.left != null) {
            root = root.left;
        }
        System.out.println("Minimum Price Product: " + root.data.displayDetails());
    }

    void searchProduct(ProductTreeNode root, String name) {

        if (root == null)
            return;
        if (root.data.pname.equalsIgnoreCase(name)) {
            System.out.println("Product found: " + root.data.displayDetails());
            searchProduct(root.left, name);
            searchProduct(root.right, name);
        } else {
            System.out.println("Product not found");
        }

    }

    void searchPrice(ProductTreeNode root, double price) {
        boolean found = false;
        if (root == null)
            return;

        if (root.data.pPrice >= price) {
            System.out.println(root.data.pPrice);
            System.out.println("Product found: " + root.data.displayDetails());
            found = true;
        }
        searchPrice(root.left, price);
        searchPrice(root.right, price);
    }

    public static void main(String[] args) {
        BstLL b = new BstLL();
        root = b.insert(root, new Product(23, "Lays", 5500));
        root = b.insert(root, new Product(12, "Pepsi", 170));
        root = b.insert(root, new Product(45, "Coke", 20000));
        root = b.insert(root, new Product(45, "Lemon juice", 5000));
        System.out.println("All Products:");
        b.displayAll(root);
        System.out.println("\nMinimum Price:");
        b.displayMinPrice(root);
        System.out.println("\nSearching for 'Pepsi':");
        b.searchProduct(root, "Pep");
        System.out.println("Product is search by price");
        b.searchPrice(root, 5000);

    }
}
