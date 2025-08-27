package DSA;

import java.util.Scanner;

public class student_01 {
    int id;
    String name;
    double cgpa;;

    student_01(int i, String n, double cg) {
        this.id = i;
        this.name = n;
        this.cgpa = cg;
    }

    public String displaydetails() {
        return id + "," + name + "," + cgpa;
    }

}

class Node {
    student_01 data;
    Node next;

    Node(student_01 d) {
        data = d;
        next = null;
    }
}

class LinkedList {
    Node head = null;

    public static void main(String[] args) {
        LinkedList l = new LinkedList();
        System.out.println();
        System.out.println();
        student_01 s1 = new student_01(1, "Sanwal", 3.1);
        student_01 s2 = new student_01(2, "Amna", 3.5);
        student_01 s3 = new student_01(3, "Ali", 2.4);
        student_01 s4 = new student_01(3, "Hasan", 2.4);
        System.out.println();
        l.IssertAtStart(s1);
        l.IssertAtStart(s2);
        l.IssertAtStart(s3);
        l.IssertAtStart(s4);
        l.display();
        l.searchBYCGPA();
    }

    public void IssertAtStart(student_01 value) {
        Node n = new Node(value);
        if (head == null) {
            head = n;
        } else {
            Node currentNode = head;
            n.next = head;
            head = n;
        }
    }

    public void display() {
        if (head == null) {
            System.out.println("LL is Empty");
        } else {
            Node currentNode = head;
            while (currentNode != null) {
                System.out.println(currentNode.data.displaydetails());
                currentNode = currentNode.next;
            }
        }
    }

    public void InsertAtEnd(student_01 obj) {
        Node n = new Node(obj);
        if (head == null) {
            head = n;
        } else {
            Node currentNode = head;
            while (currentNode.next != null) {
                head = currentNode;
            }
            currentNode = currentNode.next;
        }

    }

    public void deleteAtstart() {
        if (head == null) {
            System.out.println("Empty");
        } else {
            head = head.next;
        }
    }

    public void searchBYNAme(String name) {
        boolean found = false;
        if (head == null) {
            System.out.println("Empty");
        } else {
            Node current = head;
            while (current != null) {
                if (current.data.name.equalsIgnoreCase(name)) {
                    System.out.println(current.data.name);
                    found = true;
                }
                current = current.next;
            }
        }
        if (!found) {
            System.out.println("Name not found");
        }
    }

    Scanner sc = new Scanner(System.in);

    public void searchBYCGPA() {
        int count = 0;
        System.out.println("Enter Cgpa that you found here");
        double input = sc.nextDouble();

        boolean found = false;
        if (head == null) {
            System.out.println("LL is Empty");
        } else {
            Node current = head;
            while (current != null) {

                if (current.data.cgpa == input) {
                    System.out.println(
                            "This CGPA student found\t      " + current.data.displaydetails());
                    found = true;
                    count++;
                }
                current = current.next;

            }
            System.out.println("Total Number of studnt in this cgpa equal   " + count);
        }
        if (!found) {
            System.out.println("CGPA not found");
        }
    }
}
