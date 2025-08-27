package DSA;

public class carlinkedlist {

    carNode head = null;

    public static void main(String[] args) {
        carlinkedlist obj = new carlinkedlist();
        car c1 = new car(2, 1982, "green", "Alto", 200000);
        car c2 = new car(2, 1983, "Blue", "Cultus", 800000);
        car c3 = new car(2, 1984, "black", "Gli", 3600000);
        car c4 = new car(2, 2025, "green", "BMW", 15000000);
        car c5 = new car(2, 2026, "yellow", "Alto", 1800000);
        obj.insertAtStart(c1);
        obj.insertAtStart(c2);
        obj.insertAtStart(c3);
        obj.insertAtStart(c4);
        obj.insertAtStart(c5);
        System.out.println("\ntotal  Cars in the Linked List:");
        obj.display();
        System.out.println("\nLeast Expensive Car:");
        obj.leastExpensiveCar();
        System.out.println("\nMost Expensive Car:");
        obj.mostExpensiveCar();
    }

    void insertAtStart(car value) {
        carNode current = head;
        while (current != null) {
            if (current.data.manufacture_year == value.manufacture_year) {
                System.out.println("Car with manufacture year " + value.manufacture_year + " already exists.");
                return;
            }
            current = current.next;
        }
        carNode newNode = new carNode(value);
        newNode.next = head;
        head = newNode;
    }

    void leastExpensiveCar() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        carNode current = head;
        car least = head.data;
        while (current != null) {
            if (current.data.price < least.price) {
                least = current.data;
            }
            current = current.next;
        }
        System.out.println("Least Expensive Car: " + least.cardetails());
    }

    void mostExpensiveCar() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        carNode current = head;
        car expens = head.data;
        while (current != null) {
            if (current.data.price > expens.price) {
                expens = current.data;
            }
            current = current.next;
        }
        System.out.println("Most Expensive Car: " + expens.cardetails());
    }

    void display() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        carNode current = head;
        while (current != null) {
            System.out.println(current.data.cardetails());
            current = current.next;
        }
    }
}
