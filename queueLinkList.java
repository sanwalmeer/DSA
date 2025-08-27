package DSA;

import java.util.Scanner;

class employ {
    int employeid;
    String name;
    String designation;
    double salary;

    employ(int id, String name, String designation, double salary) {
        this.employeid = id;
        this.name = name;
        this.designation = designation;
        this.salary = salary;
    }

    public String display() {
        return "ID: " + employeid + ", Name: " + name + ", Designation: " + designation + ", Salary: " + salary;
    }
}

class EqNode {
    employ data;
    EqNode next;

    EqNode(employ d) {
        data = d;
        next = null;
    }
}

public class queueLinkList {

    EqNode front = null, rear = null;

    public void enqueue(employ e) {
        EqNode n = new EqNode(e);
        if (front == null) {
            front = n;
            rear = n;
        } else {
            rear.next = n;
            rear = n;
        }
    }

    public employ dequeue() {
        if (front == null) {
            System.out.println("Queue is Empty");
            return null;
        } else {
            employ ee = front.data;
            front = front.next;
            if (front == null) {
                rear = null;
            }
            return ee;
        }
    }

    
    public void printDetails() {
        if (front == null) {
            System.out.println("Queue is Empty");
        } else {
            EqNode current = front;
            while (current != null) {
                System.out.println(current.data.display());
                current = current.next;
            }
        }
    }

    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // int choice;
        // do {
        // System.out.println("\n=== Menu ===");
        // System.out.println("1. Add Employee");
        // System.out.println("2. Delete Employ");
        // System.out.println("3. Display All Employees");
        // System.out.println("3. Exit");
        // System.out.print("Enter your choice: ");
        // choice = sc.nextInt();
        // sc.nextLine();
        // switch (choice) {
        // case 1:
        // System.out.print("Enter employee name: ");
        // String name = sc.nextLine();

        // System.out.print("Enter employee ID: ");
        // int id = sc.nextInt();
        // sc.nextLine();
        // System.out.print("Enter employee designation: ");
        // String designation = sc.nextLine();
        // System.out.print("Enter employee salary: ");
        // double salary = sc.nextDouble();
        // employ emp = new employ(id, name, designation, salary);
        // qobj.enqueue(emp);
        // break;

        // case 2:
        // qobj.dequeue();
        // break;

        // case 3:
        // qobj.printDetails();
        // break;
        // case 4:
        // System.out.println("Exiting");
        // break;
        // default:
        // System.out.println("Invalid choice!");
        // break;
        // }
        // } while (choice != 4);
        // sc.close();
        queueLinkList qobj = new queueLinkList();
        employ e1 = new employ(43, "Ali", "CEO", 23000);
        qobj.enqueue(e1);
        qobj.printDetails();

    }
}
