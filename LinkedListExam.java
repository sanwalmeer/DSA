package DSA;

//model class
public class LinkedListExam {
    int id;
    String name;
    String gender;

    LinkedListExam(int i, String n, String g) {
        this.id = i;
        this.name = n;
        this.gender = g;
    }

    void display() {
        System.out.println(id);
        System.out.println(name);
        System.out.println(gender);
    }
}

class Node {
    LinkedListExam data;
    Node next;

    Node(LinkedListExam d) {
        data = d;
        next = null;
    }
}

class MyLinklist {
    Node head = null;

    void insertAtfirst(LinkedListExam value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
            return;
        } else {
            newNode.next = head;
            head = newNode;
        }
    }

    void insertAtEnd(LinkedListExam value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;

        } else {
            Node currentNode = head;
            while (currentNode.next != null) {
                currentNode = currentNode.next;

            }
            currentNode.next = newNode;
        }
    }

    void displayNode() {
        if (head == null) {
            System.out.println("Link List is Empty");
        } else {
            Node currentNode = head;
            while (currentNode != null) {
                currentNode.data.display();
                currentNode = currentNode.next;
            }
        }
    }

    int countNode() {
        int count = 0;
        if (head == null) {
            System.out.println("Link List is Empty");
        } else {
            Node currentNode = head;
            while (currentNode != null) {
                count++;
                currentNode = currentNode.next;

            }
        }
        return count;
    }

    public void insertNodeAtspecificPosition(LinkedListExam obj, int posi) {
        Node newNode = new Node(obj);
        if (posi == 0) {
            newNode.next = head;
            head = newNode;
            return;
        }
        Node currentNode = head;
        int count = 0;
        while (currentNode != null && count < posi - 1) {
            currentNode = currentNode.next;
            count++;
        }
        if (currentNode == null) {
            System.out.println("Position out of bound");
            return;
        }
        newNode.next = currentNode.next;
        currentNode.next = newNode;
    }

    void deleteatspecificPosition(LinkedListExam target) {
        if (head == null) {
            System.out.println("Link List is Empty");
            return;
        }
        if (head.data == target) {
            System.out.println("Deleteing this node");
            head = head.next;
            return;
        }

        Node currentNode = head;
        int count = 0;
        while (currentNode.next != null) {

            if (currentNode.next.data == target) {
                System.out.println("Deleting node with this name " + target.name);
                currentNode.next = currentNode.next.next;
                return;
            }
            currentNode = currentNode.next;
        }

        System.out.println("Node not found here!!S");
    }

    void seachByName(String name) {
        boolean found = false;
        if (head == null) {
            System.out.println("EMpty");
        }
        Node currentNode = head;
        int indx = 0;
        while (currentNode != null) {
            if (currentNode.data.name.equalsIgnoreCase(name)) {
                System.out.println("Name found  ");
                currentNode.data.display();
                found = true;
            }
            currentNode = currentNode.next;
            indx++;
        }
        if (!found) {
            System.out.println("Node Not existing here");
        }
    }
}

class Main {
    public static void main(String[] args) {
        MyLinklist obj = new MyLinklist();
        LinkedListExam l1 = new LinkedListExam(4, "Ali", "Male");
        LinkedListExam l2 = new LinkedListExam(6, "hasan", "Male");
        LinkedListExam l3 = new LinkedListExam(5, "ZAin", "Male");
        LinkedListExam l4 = new LinkedListExam(2, "Assam", "Male");
        LinkedListExam l5 = new LinkedListExam(7, "Amna", "FeMale");
        System.out.println("========================================");
        obj.insertAtfirst(l1);
        obj.displayNode();
        System.out.println("========================================================");
        obj.insertAtfirst(l2);
        obj.displayNode();
        System.out.println("========================================================");
        obj.displayNode();
        obj.insertAtfirst(l3);
        obj.displayNode();
        obj.insertNodeAtspecificPosition(l5, 3);
        obj.countNode();
        System.out.println("Node Before deleting");
        obj.displayNode();
        obj.deleteatspecificPosition(l2);
        System.out.println("After Deleteing");
        obj.displayNode();
        obj.seachByName("Assam");
        obj.displayNode();
    }
}
