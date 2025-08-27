package DSA;

import java.util.Scanner;

class EmployLLStack {
    int employid;
    String employname;
    String employdesignation;
    double employsalry;

    EmployLLStack(int id, String name, String designation, double salary) {
        this.employid = id;
        this.employname = name;
        this.employdesignation = designation;
        this.employsalry = salary;
    }

    public String display() {
        return "ID: " + employid + ", Name: " + employname + ", Designation: " + employdesignation + ", Salary: "
                + employsalry;
    }
}

class NodeStack {
    EmployLLStack data;
    NodeStack next;

    NodeStack(EmployLLStack d) {
        data = d;
        next = null;
    }
}

class EmployLL {
    NodeStack top = null;

    public void pushAddEmply(EmployLLStack obj) {
        NodeStack n = new NodeStack(obj);
        n.next = top;
        top = n;
    }

    public void displayAllData() {
        if (top == null) {
            System.out.println("Stack is Empty");
        } else {
            NodeStack current = top;
            while (current != null) {
                System.out.println(current.data.display());
                current = current.next;
            }
        }
    }

    public void removeById(int id) {
        if (top == null) {
            System.out.println("Stack is Empty");
            return;
        }
        NodeStack temp = top;
        NodeStack prev = null;

        while (temp != null) {
            if (temp.data.employid == id) {
                if (prev == null) {
                    top = temp.next;
                } else {
                    prev.next = temp.next;
                }
                System.out.println("Employee with ID " + id + " removed.");
                return;
            }
            prev = temp;
            temp = temp.next;
        }

        System.out.println("Employee with ID " + id + " not found.");
    }

    public void displayHighestPaid() {
        if (top == null) {
            System.out.println("Stack is Empty");
            return;

        }

        NodeStack current = top;
        EmployLLStack highest = current.data;

        while (current != null) {
            if (current.data.employsalry > highest.employsalry) {
                highest = current.data;
            }
            current = current.next;
        }

        System.out.println("Highest Paid Employee:");
        System.out.println(highest.display());
    }
}

public class EmployStack {
    public static void main(String[] args) {
        EmployLL e = new EmployLL();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Menu ===");
            System.out.println("1. Add Employee");
            System.out.println("2. Remove Employee by ID");
            System.out.println("3. Display Highest Paid Employee");
            System.out.println("4. Display All Employees");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter employee name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter employee designation: ");
                    String designation = sc.nextLine();

                    System.out.print("Enter employee salary: ");
                    double salary = sc.nextDouble();

                    EmployLLStack emp = new EmployLLStack(id, name, designation, salary);
                    e.pushAddEmply(emp);
                    break;

                case 2:
                    System.out.print("Enter employee ID to remove: ");
                    int removeId = sc.nextInt();
                    e.removeById(removeId);
                    break;

                case 3:
                    e.displayHighestPaid();
                    break;

                case 4:
                    e.displayAllData();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
                    break;
            }

        } while (choice != 5);
        sc.close();
    }
}
