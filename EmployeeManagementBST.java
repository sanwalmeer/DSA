package DSA;

import java.util.Scanner;

class Employee {
    int e_id;
    String e_name;
    String e_designation;
    double e_salary;
    int e_year_of_exp;

    Employee(int id, String name, String designation, double salary, int years) {
        this.e_id = id;
        this.e_name = name;
        this.e_designation = designation;
        this.e_salary = salary;
        this.e_year_of_exp = years;
    }

    void display() {
        System.out.println("ID: " + e_id);
        System.out.println("Name: " + e_name);
        System.out.println("Designation: " + e_designation);
        System.out.println("Salary: " + e_salary);
        System.out.println("Years of Experience: " + e_year_of_exp);
        System.out.println("-----------------------------------");
    }
}

class Node {
    Employee data;
    Node left, right;

    Node(Employee emp) {
        data = emp;
        left = right = null;
    }
}

class BST {
    Node root;

    void insert(Employee emp) {
        root = insertRec(root, emp);
    }

    Node insertRec(Node root, Employee emp) {
        if (root == null) {
            root = new Node(emp);
            return root;
        }
        if (emp.e_id < root.data.e_id)
            root.left = insertRec(root.left, emp);
        else if (emp.e_id > root.data.e_id)
            root.right = insertRec(root.right, emp);
        else
            System.out.println("Employee with this ID already exists.");
        return root;
    }

    void displayAll() {
        if (root == null) {
            System.out.println("No employees found.");
            return;
        }
        inorder(root);
    }

    void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            root.data.display();
            inorder(root.right);
        }
    }

    void mostExperienced() {
        if (root == null) {
            System.out.println("No employees found.");
            return;
        }
        Employee mostExp = findMostExperienced(root, root.data);
        System.out.println("Most Experienced Employee:");
        mostExp.display();
    }

    Employee findMostExperienced(Node root, Employee maxEmp) {
        if (root == null)
            return maxEmp;
        if (root.data.e_year_of_exp > maxEmp.e_year_of_exp)
            maxEmp = root.data;
        maxEmp = findMostExperienced(root.left, maxEmp);
        maxEmp = findMostExperienced(root.right, maxEmp);
        return maxEmp;
    }

    void remove(int id) {
        root = removeRec(root, id);
    }

    Node removeRec(Node root, int id) {
        if (root == null) {
            System.out.println("Employee not found.");
            return root;
        }
        if (id < root.data.e_id)
            root.left = removeRec(root.left, id);
        else if (id > root.data.e_id)
            root.right = removeRec(root.right, id);
        else {
            if (root.left == null)
                return root.right;
            else if (root.right == null)
                return root.left;

            root.data = minValue(root.right);
            root.right = removeRec(root.right, root.data.e_id);
        }
        return root;
    }

    Employee minValue(Node root) {
        Employee minv = root.data;
        while (root.left != null) {
            minv = root.left.data;
            root = root.left;
        }
        return minv;
    }

    void displaySpecific(int id) {
        Node empNode = search(root, id);
        if (empNode != null) {
            empNode.data.display();
        } else {
            System.out.println("Employee not found.");
        }
    }

    Node search(Node root, int id) {
        if (root == null || root.data.e_id == id)
            return root;
        if (id < root.data.e_id)
            return search(root.left, id);
        return search(root.right, id);
    }
}

public class EmployeeManagementBST {
    public static void main(String[] args) {
        BST bst = new BST();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Display Most Experienced Employee");
            System.out.println("4. Remove Specific Employee");
            System.out.println("5. Display Data of Specific Employee");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Designation: ");
                    String designation = sc.nextLine();
                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();
                    System.out.print("Enter Years of Experience: ");
                    int years = sc.nextInt();
                    bst.insert(new Employee(id, name, designation, salary, years));
                    break;

                case 2:
                    bst.displayAll();
                    break;

                case 3:
                    bst.mostExperienced();
                    break;

                case 4:
                    System.out.print("Enter ID to remove: ");
                    int removeId = sc.nextInt();
                    bst.remove(removeId);
                    break;

                case 5:
                    System.out.print("Enter ID to search: ");
                    int searchId = sc.nextInt();
                    bst.displaySpecific(searchId);
                    break;

                case 6:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 6);

        sc.close();
    }
}
