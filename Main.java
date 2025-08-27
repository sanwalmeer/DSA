package DSA;

class Product {
    int productId;
    String productName;
    int productPrice;

    Product(int id, String name, int price) {
        this.productId = id;
        this.productName = name;
        this.productPrice = price;
    }

    public String toString() {
        return "ID: " + productId + ", Name: " + productName + ", Price: " + productPrice;
    }
}

class TNode {
    Product data;
    TNode left, right;

    TNode(Product p) {
        data = p;
        left = right = null;
    }
}

class ProductBST {
    TNode root;

    public TNode insert(TNode root, Product p) {
        if (root == null) {
            return new TNode(p);
        }
        if (p.productPrice < root.data.productPrice) {
            root.left = insert(root.left, p);
        } else {
            root.right = insert(root.right, p);
        }
        return root;
    }

    public void displayAll(TNode root) {
        if (root != null) {
            displayAll(root.left);
            System.out.println(root.data);
            displayAll(root.right);
        }
    }

    public void displayMinPriceProduct(TNode root) {
        if (root == null) {
            System.out.println("Tree is empty!");
            return;
        }
        while (root.left != null) {
            root = root.left;
        }
        System.out.println("Min Price Product -> " + root.data);
    }

    public Product search(TNode root, String name) {
        if (root == null)
            return null;

        if (root.data.productName.equalsIgnoreCase(name)) {
            return root.data;
        }

        Product leftSearch = search(root.left, name);
        if (leftSearch != null)
            return leftSearch;

        return search(root.right, name);
    }

    public static void main(String[] args) {
        ProductBST bst = new ProductBST();

        bst.root = bst.insert(bst.root, new Product(1, "Laptop", 700));
        bst.root = bst.insert(bst.root, new Product(2, "Mouse", 50));
        bst.root = bst.insert(bst.root, new Product(3, "Keyboard", 150));
        bst.root = bst.insert(bst.root, new Product(4, "Monitor", 300));

        System.out.println("\nAll Products (Ascending by Price):");
        bst.displayAll(bst.root);

        System.out.println("\nProduct with Minimum Price:");
        bst.displayMinPriceProduct(bst.root);

        System.out.println("\nSearch Product:");
        Product result = bst.search(bst.root, "Keyboard");
        if (result != null)
            System.out.println("Found -> " + result);
        else
            System.out.println("Product not found!");
    }
}
